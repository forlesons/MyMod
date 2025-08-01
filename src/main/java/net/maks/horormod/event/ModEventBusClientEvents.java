package net.maks.horormod.event;

import net.maks.horormod.HororMod;
import net.maks.horormod.entity.client.herobrine.HerobrineModel;
import net.maks.horormod.entity.client.ModModelLayers;
import net.maks.horormod.entity.client.luiza.LuizaModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HororMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.HEROBRINE_LAYER, HerobrineModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.LUIZA_LAYER, LuizaModel::createBodyLayer);
    }
}
