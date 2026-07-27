package net.marmar.kawsarimpuy.datagen.loot;

import net.marmar.kawsarimpuy.datagen.loot.entity.VanillaLootTables;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;

public class KawLootTableProvider {
    public static LootTableProvider create(PackOutput output){
        return new LootTableProvider(output, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(VanillaLootTables::new, LootContextParamSets.ENTITY)
        ));
    }
}
