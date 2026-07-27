package net.marmar.kawsarimpuy.datagen;


import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.datagen.lang.EnglishLangProvider;
import net.marmar.kawsarimpuy.datagen.lang.SpanishLangProvider;
import net.marmar.kawsarimpuy.datagen.loot.KawLootTableProvider;
import net.marmar.kawsarimpuy.client.model.block.KawBlockStateProvider;
import net.marmar.kawsarimpuy.client.model.item.KawItemModelProvider;
import net.marmar.kawsarimpuy.datagen.recipe.KawRecipeProvider;
import net.marmar.kawsarimpuy.datagen.tag.KawBiomeTagGenerator;
import net.marmar.kawsarimpuy.datagen.tag.KawBlockTagGenerator;
import net.marmar.kawsarimpuy.datagen.tag.KawItemTagGenerator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = Kawsarimpuy.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class KawDataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        //Datapack provider
        generator.addProvider(event.includeServer(), new KawDatapackProvider(packOutput, lookupProvider));

        //Recipes
        generator.addProvider(event.includeServer(), new KawRecipeProvider(packOutput));

        //Loot tables
        generator.addProvider(event.includeServer(), KawLootTableProvider.create(packOutput));

        //Tags
        KawBlockTagGenerator blockTagGenerator = generator.addProvider(event.includeServer(),
                new KawBlockTagGenerator(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(event.includeServer(), new KawItemTagGenerator(packOutput, lookupProvider, blockTagGenerator.contentsGetter(),
                existingFileHelper));
        generator.addProvider(event.includeServer(), new KawBiomeTagGenerator(packOutput, lookupProvider, existingFileHelper));

        //Lang
        generator.addProvider(event.includeClient(), new EnglishLangProvider(packOutput));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_ar"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_uy"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_cl"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_ec"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_es"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_mx"));
        generator.addProvider(event.includeClient(), new SpanishLangProvider(packOutput, "es_ve"));

        //Models
        generator.addProvider(event.includeClient(), new KawBlockStateProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new KawItemModelProvider(packOutput, existingFileHelper));
    }
}
