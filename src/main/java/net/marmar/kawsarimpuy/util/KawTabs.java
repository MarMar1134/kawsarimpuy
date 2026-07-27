package net.marmar.kawsarimpuy.util;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.block.KawBlocks;
import net.marmar.kawsarimpuy.item.KawItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class KawTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(
            Registries.CREATIVE_MODE_TAB, Kawsarimpuy.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BUILDING_BLOCKS = CREATIVE_TABS.register(
            "building_blocks", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(KawBlocks.CHISELED_POLISHED_DIORITE.get()))
                    .title(Component.translatable("tab." + Kawsarimpuy.MOD_ID + ".building_blocks"))
                    .withTabsAfter(KawTabs.SPAWN_EGGS.getId())
                    .displayItems((conditions, output) -> {
                        //Chiseled D, A, G
                        output.accept(KawBlocks.CHISELED_DIORITE.get());
                        output.accept(KawBlocks.CHISELED_ANDESITE.get());
                        output.accept(KawBlocks.CHISELED_GRANITE.get());

                        //Chiseled polished D, A, G
                        output.accept(KawBlocks.CHISELED_POLISHED_DIORITE.get());
                        output.accept(KawBlocks.CHISELED_POLISHED_ANDESITE.get());
                        output.accept(KawBlocks.CHISELED_POLISHED_GRANITE.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> SPAWN_EGGS = CREATIVE_TABS.register(
            "spawn_eggs", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(KawItems.PUMA_SPAWN_EGG.get()))
                    .title(Component.translatable("tab." + Kawsarimpuy.MOD_ID + ".spawn_eggs"))
                    .withTabsBefore(KawTabs.BUILDING_BLOCKS.getId())
                    .withTabsAfter(KawTabs.FOOD.getId())
                    .displayItems((conditions, output) -> {
                        output.accept(KawItems.PUMA_SPAWN_EGG.get());
                    })
                    .build());

    public static final RegistryObject<CreativeModeTab> FOOD = CREATIVE_TABS.register(
            "food", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(KawItems.COOKED_LLAMA_MEAT.get()))
                    .title(Component.translatable("tab." + Kawsarimpuy.MOD_ID + ".food"))
                    .withTabsBefore(KawTabs.SPAWN_EGGS.getId())
                    .displayItems((conditions, output) -> {
                        //Food
                        output.accept(KawItems.LLAMA_MEAT.get());
                        output.accept(KawItems.COOKED_LLAMA_MEAT.get());
                    } )
                    .build());



    public static void register(IEventBus eventBus){
        Kawsarimpuy.LOGGER.info("Registering Kawsarimpuy Creative mode tabs...");
        CREATIVE_TABS.register(eventBus);
    }
}
