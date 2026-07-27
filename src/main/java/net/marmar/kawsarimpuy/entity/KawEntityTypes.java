package net.marmar.kawsarimpuy.entity;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.entity.puma.Puma;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class KawEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(
            Registries.ENTITY_TYPE, Kawsarimpuy.MOD_ID);

    public static final RegistryObject<EntityType<Puma>> PUMA = ENTITY_TYPES.register(
            "puma", () -> EntityType.Builder.of(Puma::new, MobCategory.CREATURE)
                    .sized(0.9f, 1f).build("puma"));

    public static void register(IEventBus eventBus){
        Kawsarimpuy.LOGGER.info("Registering Kawsarimpuy entities...");
        ENTITY_TYPES.register(eventBus);
    }
}
