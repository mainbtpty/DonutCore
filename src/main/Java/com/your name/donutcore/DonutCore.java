package com.yourname.donutcore;

import org.bukkit.plugin.java.JavaPlugin;

public final class DonutCore extends JavaPlugin {

    @Override
    public void onEnable() {
        // 1. Register our custom tool block breaking mechanics
        getServer().getPluginManager().registerEvents(new CustomToolListener(this), this);
        
        // 2. Register the in-game command to spawn the item
        if (this.getCommand("givehammer") != null) {
            this.getCommand("givehammer").setExecutor(new GiveHammerCommand(this));
        }
        
        getLogger().info("DonutCore has been successfully enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("DonutCore has been safely disabled.");
    }
}
