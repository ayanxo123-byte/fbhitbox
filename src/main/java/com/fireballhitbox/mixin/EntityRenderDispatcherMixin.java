package com.fireballhitbox.mixin;

import com.fireballhitbox.FireballHitboxConfig;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tessellator;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.LargeFireballEntity;
import net.minecraft.entity.projectile.SmallFireballEntity;
import net.minecraft.util.math.Box;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

    @Inject(
        method = "render(Lnet/minecraft/entity/Entity;DDDFFZ)V",
        at = @At("TAIL")
    )
    private void onRenderEntity(
        Entity entity,
        double x,
        double y,
        double z,
        float yaw,
        float tickDelta,
        boolean forceHitbox,
        CallbackInfo ci
    ) {
        if (!FireballHitboxConfig.enabled || !(entity instanceof FireballEntity)) {
            return;
        }
        if (entity instanceof LargeFireballEntity && !FireballHitboxConfig.largeFireballs) {
            return;
        }
        if (entity instanceof SmallFireballEntity && !FireballHitboxConfig.smallFireballs) {
            return;
        }

        Box base = entity.getShape();
        if (base == null) {
            return;
        }

        double inf = FireballHitboxConfig.inflation;
        Box box = base
                .move(-entity.x, -entity.y, -entity.z)
                .move(x, y, z)
                .expand(inf, inf, inf);

        float a = (FireballHitboxConfig.colorA & 0xFF) / 255.0f;
        float r = (FireballHitboxConfig.colorR & 0xFF) / 255.0f;
        float g = (FireballHitboxConfig.colorG & 0xFF) / 255.0f;
        float b = (FireballHitboxConfig.colorB & 0xFF) / 255.0f;

        GlStateManager.pushMatrix();
        GlStateManager.disableTexture();
        GlStateManager.disableLighting();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GlStateManager.depthMask(false);
        if (FireballHitboxConfig.throughWalls) {
            GlStateManager.disableDepth();
        }
        GL11.glLineWidth(FireballHitboxConfig.lineWidth);

        try {
            drawOutlinedBox(box, r, g, b, a);
        } finally {
            GL11.glLineWidth(1.0f);
            if (FireballHitboxConfig.throughWalls) {
                GlStateManager.enableDepth();
            }
            GlStateManager.depthMask(true);
            GlStateManager.disableBlend();
            GlStateManager.enableLighting();
            GlStateManager.enableTexture();
            GlStateManager.popMatrix();
        }
    }

    private void drawOutlinedBox(Box box, float r, float g, float b, float a) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuilder();

        buffer.begin(GL11.GL_LINES, DefaultVertexFormat.POSITION_COLOR);
        // Bottom face
        edge(buffer, box.minX, box.minY, box.minZ, box.maxX, box.minY, box.minZ, r, g, b, a);
        edge(buffer, box.maxX, box.minY, box.minZ, box.maxX, box.minY, box.maxZ, r, g, b, a);
        edge(buffer, box.maxX, box.minY, box.maxZ, box.minX, box.minY, box.maxZ, r, g, b, a);
        edge(buffer, box.minX, box.minY, box.maxZ, box.minX, box.minY, box.minZ, r, g, b, a);
        // Top face
        edge(buffer, box.minX, box.maxY, box.minZ, box.maxX, box.maxY, box.minZ, r, g, b, a);
        edge(buffer, box.maxX, box.maxY, box.minZ, box.maxX, box.maxY, box.maxZ, r, g, b, a);
        edge(buffer, box.maxX, box.maxY, box.maxZ, box.minX, box.maxY, box.maxZ, r, g, b, a);
        edge(buffer, box.minX, box.maxY, box.maxZ, box.minX, box.maxY, box.minZ, r, g, b, a);
        // Vertical pillars
        edge(buffer, box.minX, box.minY, box.minZ, box.minX, box.maxY, box.minZ, r, g, b, a);
        edge(buffer, box.maxX, box.minY, box.minZ, box.maxX, box.maxY, box.minZ, r, g, b, a);
        edge(buffer, box.maxX, box.minY, box.maxZ, box.maxX, box.maxY, box.maxZ, r, g, b, a);
        edge(buffer, box.minX, box.minY, box.maxZ, box.minX, box.maxY, box.maxZ, r, g, b, a);
        tessellator.end();
    }

    private void edge(
        BufferBuilder buffer,
        double x1, double y1, double z1,
        double x2, double y2, double z2,
        float r, float g, float b, float a
    ) {
        buffer.vertex(x1, y1, z1).color(r, g, b, a).nextVertex();
        buffer.vertex(x2, y2, z2).color(r, g, b, a).nextVertex();
    }
}
