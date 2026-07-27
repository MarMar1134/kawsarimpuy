package net.marmar.kawsarimpuy.datagen.lang;

import net.marmar.kawsarimpuy.Kawsarimpuy;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public abstract class AbstractLangProvider extends LanguageProvider {
    public AbstractLangProvider(PackOutput output, String locale) {
        super(output, Kawsarimpuy.MOD_ID, locale);
    }

    protected void addCreativeModeTab(String pTabId, String pTitle){
        this.add(pTabId, pTitle);
    }
}
