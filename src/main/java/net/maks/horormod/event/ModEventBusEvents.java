package net.maks.horormod.event;

import net.maks.horormod.HororMod;
import net.maks.horormod.entity.ModEntities;
import net.maks.horormod.entity.custom.herobrine.HerobrineEntity;
import net.maks.horormod.entity.custom.luiza.LuizaEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HororMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.HEROBRINE.get(), HerobrineEntity.createAttributes().build());
        event.put(ModEntities.LUIZA.get(), LuizaEntity.createAttributes().build());
    }
}