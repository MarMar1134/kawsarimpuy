package net.marmar.kawsarimpuy.event;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.entity.puma.Puma;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Kawsarimpuy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class KawModEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event){
        //Puma
        event.put(KawEntityTypes.PUMA.get(), Puma.createPumaAttributes().build());
    }

    @SubscribeEvent
    public static void registerMobSpawns(SpawnPlacementRegisterEvent event){
        event.register(KawEntityTypes.PUMA.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
    }
}
