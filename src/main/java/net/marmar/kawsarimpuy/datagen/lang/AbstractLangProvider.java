package net.marmar.kawsarimpuy.datagen.lang;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.data.PackOutput;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;

public abstract class AbstractLangProvider extends LanguageProvider {
    public AbstractLangProvider(PackOutput output, String locale) {
        super(output, Kawsarimpuy.MOD_ID, locale);
    }

    protected void addCreativeModeTab(String pTabId, String pTitle){
        this.add("tab." + Kawsarimpuy.MOD_ID + "." + pTabId, pTitle);
    }

    protected void addEntity(EntityType<?> pEntity, String pName, RegistryObject<Item> pEgg, String pEggName){
        this.add(pEntity, pName);
        this.addItem(pEgg, pName);
    }
    protected void addEntitySounds(String pEntity, String pIdle, String pStep, String pHurt, String pDeath){
        this.add("sound." + Kawsarimpuy.MOD_ID + "." + pEntity + "_ambient", pIdle);
        this.add("sound." + Kawsarimpuy.MOD_ID + "." + pEntity + "_step", pStep);
        this.add("sound." + Kawsarimpuy.MOD_ID + "." + pEntity + "_hurt", pHurt);
        this.add("sound." + Kawsarimpuy.MOD_ID + "." + pEntity + "_death", pDeath);
    }
}
