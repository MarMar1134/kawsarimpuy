package net.marmar.kawsarimpuy.datagen.tag;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class KawTags {
    public static class Biomes {
        public static final TagKey<Biome> CAN_SPAWN_PUMA = biomeTag("can_spawn_puma");

        private static TagKey<Biome> biomeTag(String pKey){
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID, pKey));
        }
    }
}
