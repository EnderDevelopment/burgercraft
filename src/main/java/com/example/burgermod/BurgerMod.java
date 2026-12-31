package com.example.burgermod;

import net.fabricmc.api.ModInitializer;

public class BurgerMod implements ModInitializer {
    public static final String MOD_ID = "burgermod";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
