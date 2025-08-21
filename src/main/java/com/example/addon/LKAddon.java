package me.lk.addon; // change from com.example.addon

import meteordevelopment.meteorclient.addons.MeteorAddon;

public class LKAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        System.out.println("LK-Addon initialized!");
        // register your modules here later
    }

    @Override
    public String getPackage() {
        return "me.lk.addon"; // must match your new package
    }
}
