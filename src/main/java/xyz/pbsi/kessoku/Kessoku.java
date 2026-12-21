package xyz.pbsi.kessoku;

import org.bukkit.plugin.java.JavaPlugin;

public final class Kessoku extends JavaPlugin {
    private static Kessoku INSTANCE;
    @Override
    public void onEnable() {
        INSTANCE = this;
        getServer().getPluginManager().registerEvents(new EndPortal(), this);
        this.getLogger().info("Initialized");
    }

    @Override
    public void onDisable() {
        this.getLogger().info("Shutdown");
    }
    public static Kessoku getInstance()
    {
        return INSTANCE;
    }

}
