package net.maks.horormod.entity;

import net.maks.horormod.HororMod;
import net.maks.horormod.entity.custom.herobrine.HerobrineEntity;
import net.maks.horormod.entity.custom.luiza.LuizaEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HororMod.MOD_ID);

    public static final RegistryObject<EntityType<HerobrineEntity>> HEROBRINE =
            ENTITY_TYPES.register("herobrine", () -> EntityType.Builder.of(HerobrineEntity::new, MobCategory.CREATURE)
                    .sized(1f, 2f).build("HEROBRINE"));

    public static final RegistryObject<EntityType<LuizaEntity>> LUIZA =
            ENTITY_TYPES.register("luiza", () -> EntityType.Builder.of(LuizaEntity::new, MobCategory.CREATURE)
                    .sized(1f, 2f).build("LUIZA"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
