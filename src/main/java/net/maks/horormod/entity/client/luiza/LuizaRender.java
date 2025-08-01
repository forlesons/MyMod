package net.maks.horormod.entity.client.luiza;

import com.mojang.blaze3d.vertex.PoseStack;
import net.maks.horormod.entity.client.ModModelLayers;
import net.maks.horormod.entity.custom.herobrine.HerobrineEntity;
import net.maks.horormod.entity.custom.luiza.LuizaEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class LuizaRender extends MobRenderer<LuizaEntity, LuizaModel<LuizaEntity>> {
    public LuizaRender(EntityRendererProvider.Context pContext) {
        super(pContext, new LuizaModel<LuizaEntity>(pContext.bakeLayer(ModModelLayers.LUIZA_LAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(LuizaEntity pEntity) {
        return LuizaModel.LAYER_LOCATION;
        //return null;
    }

    @Override
    public void render(LuizaEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack,
                       MultiBufferSource pBuffer, int pPackedLight) {
        if (pEntity.isBaby()) {
            pMatrixStack.scale(1f, 1.8f, 1f);
        }


        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}
