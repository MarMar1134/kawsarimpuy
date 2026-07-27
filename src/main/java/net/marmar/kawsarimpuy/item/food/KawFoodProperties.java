package net.marmar.kawsarimpuy.item.food;

import net.minecraft.world.food.FoodProperties;

public class KawFoodProperties {
    //Llama
    public static final FoodProperties LLAMA_MEAT = new FoodProperties.Builder()
            .meat().nutrition(4)
            .saturationMod(0.3F)
            .build();
    public static final FoodProperties COOKED_LLAMA_MEAT = new FoodProperties.Builder()
            .meat().nutrition(8)
            .saturationMod(0.5f)
            .build();

    //Charqui
    public static final FoodProperties CHARQUI = new FoodProperties.Builder()
            .meat()
            .nutrition(14)
            .saturationMod(1f)
            .build();
}
