package net.marmar.kawsarimpuy.datagen.lang;

import net.marmar.kawsarimpuy.block.KawBlocks;
import net.marmar.kawsarimpuy.entity.KawEntityTypes;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.data.PackOutput;

public class EnglishLangProvider extends AbstractLangProvider {
    public EnglishLangProvider(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        //Tabs
        addCreativeModeTab("food", "Mikuna");
        addCreativeModeTab("building_blocks", "Wasi Ruway Bloque");
        addCreativeModeTab("spawn_eggs", "Uhukuna");

        //Chiseled D, A, G
        addBlock(KawBlocks.CHISELED_DIORITE, "Chiseled diorite");
        addBlock(KawBlocks.CHISELED_ANDESITE, "Chiseled andesite");
        addBlock(KawBlocks.CHISELED_GRANITE, "Chiseled granite");

        //Chiseled polished D, A, G
        addBlock(KawBlocks.CHISELED_POLISHED_DIORITE, "Chiseled polished diorite");
        addBlock(KawBlocks.CHISELED_POLISHED_ANDESITE, "Chiseled polished andesite");
        addBlock(KawBlocks.CHISELED_POLISHED_GRANITE, "Chiseled polished granite");

        //Food
        addItem(KawItems.LLAMA_MEAT, "Llama meat");
        addItem(KawItems.COOKED_LLAMA_MEAT, "Cooked llama meat");

        //Puma
        addEntity(KawEntityTypes.PUMA.get(), "Puma", KawItems.PUMA_SPAWN_EGG, "Spawn Puma");
        addEntitySounds("puma", "Puma growling", "Puma walking", "Puma hurt", "Puma dying");
    }
}
