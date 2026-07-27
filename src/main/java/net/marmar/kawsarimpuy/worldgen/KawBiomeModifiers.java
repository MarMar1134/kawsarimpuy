package net.marmar.kawsarimpuy.worldgen;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.datagen.tag.KawTags;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;

public class KawBiomeModifiers {
    //Mobs
    public static final ResourceKey<BiomeModifier> ADD_PUMA = registerKey("add_puma");

    public static void bootstrap(BootstapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_PUMA, new ForgeBiomeModifiers.AddSpawnsBiomeModifier(
                biomes.getOrThrow(KawTags.Biomes.CAN_SPAWN_PUMA),
                List.of(new MobSpawnSettings.SpawnerData(KawEntityTypes.PUMA.get(), 90, 2, 4))));
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(Kawsarimpuy.MOD_ID, name));
    }
}
