package net.marmar.kawsarimpuy.client.render.entity.puma;

import com.mojang.blaze3d.vertex.PoseStack;
import net.marmar.kawsarimpuy.client.model.entity.puma.PumaModel;
import net.marmar.kawsarimpuy.client.render.KawModelLayers;
import net.marmar.kawsarimpuy.entity.puma.Puma;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class PumaRenderer extends MobRenderer<Puma, PumaModel<Puma>> {
    public PumaRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new PumaModel<>(pContext.bakeLayer(KawModelLayers.PUMA)), 0.5f);
    }

    @Override
    protected void scale(Puma pLivingEntity, PoseStack pPoseStack, float pPartialTickTime) {
        pPoseStack.scale(1.4f, 1.4f, 1.4f);
        super.scale(pLivingEntity, pPoseStack, pPartialTickTime);
    }

    @Override
    public ResourceLocation getTextureLocation(Puma pPuma) {
        return pPuma.getTextureLocation();
    }
}
