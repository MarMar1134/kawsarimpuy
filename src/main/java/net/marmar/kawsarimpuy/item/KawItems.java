package net.marmar.kawsarimpuy.item;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.marmar.kawsarimpuy.item.food.KawFoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class KawItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
            ForgeRegistries.ITEMS, Kawsarimpuy.MOD_ID);

    //Food
    public static final RegistryObject<Item> LLAMA_MEAT = ITEMS.register(
            "llama_meat", () -> new Item(new Item.Properties().food(KawFoodProperties.LLAMA_MEAT)));
    public static final RegistryObject<Item> COOKED_LLAMA_MEAT = ITEMS.register(
            "cooked_llama_meat", () -> new Item(new Item.Properties().food(KawFoodProperties.COOKED_LLAMA_MEAT)));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
