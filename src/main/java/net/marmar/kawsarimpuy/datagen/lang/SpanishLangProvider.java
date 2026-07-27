package net.marmar.kawsarimpuy.datagen.lang;

import net.marmar.kawsarimpuy.block.KawBlocks;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.data.PackOutput;

public class SpanishLangProvider extends AbstractLangProvider {
    public SpanishLangProvider(PackOutput output, String locale) {
        super(output, locale);
    }

    @Override
    protected void addTranslations() {
        //Tabs
        addCreativeModeTab("food", "Mikuna");
        addCreativeModeTab("building_blocks", "Wasi Ruway Bloque");
        addCreativeModeTab("spawn_eggs", "Uhukuna");

        //Chiseled D, A, G
        addBlock(KawBlocks.CHISELED_DIORITE, "Diorita cincelada");
        addBlock(KawBlocks.CHISELED_ANDESITE, "Andesita cincelada");
        addBlock(KawBlocks.CHISELED_GRANITE, "Granito cincelado");

        //Chiseled polished D, A, G
        addBlock(KawBlocks.CHISELED_POLISHED_DIORITE, "Diorita pulida cincelada");
        addBlock(KawBlocks.CHISELED_POLISHED_ANDESITE, "Andesita pulida cincelada");
        addBlock(KawBlocks.CHISELED_POLISHED_GRANITE, "Granito pulido cincelado");

        //Food
        addItem(KawItems.LLAMA_MEAT, "Carne de llama");
        addItem(KawItems.COOKED_LLAMA_MEAT, "Llama asada");

        //Puma
        addEntity(KawEntityTypes.PUMA.get(), "Puma", KawItems.PUMA_SPAWN_EGG, "Generar Puma");
        addEntitySounds("puma", "Puma gruñendo", "Puma caminando", "Puma lastimado", "Puma muriendo");
    }
}
