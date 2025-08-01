package net.maks.horormod.entity.client.herobrine;

import com.mojang.blaze3d.vertex.PoseStack;
import net.maks.horormod.entity.client.ModModelLayers;
import net.maks.horormod.entity.custom.herobrine.HerobrineEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class HerobrineRender extends MobRenderer<HerobrineEntity, HerobrineModel<HerobrineEntity>> {
    public HerobrineRender(EntityRendererProvider.Context pContext) {
        super(pContext, new HerobrineModel<>(pContext.bakeLayer(ModModelLayers.HEROBRINE_LAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(HerobrineEntity pEntity) {
        return HerobrineModel.LAYER_LOCATION;
        //return null;
    }

    @Override
    public void render(HerobrineEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if (pEntity.isBaby()) {
            pMatrixStack.scale(1f, 1.8f, 1f);
        }


        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}
