package org.togudv.replaceMobSpawns;

import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.togudv.replaceMobSpawns.configs.MainConfig;
import org.togudv.replaceMobSpawns.listeners.OnMobSpawn;
import org.togudv.replaceMobSpawns.replacements.Replacement;
import org.togudv.replaceMobSpawns.commands.ReloadCommand;
import org.bukkit.event.HandlerList;

import java.util.List;

public final class ReplaceMobSpawns extends JavaPlugin {

    MainConfig config = new MainConfig(this);
    List<Replacement> replacements;
    OnMobSpawn onMobSpawn;

    @Override
    public void onEnable() {
        config.saveDefaultConfig();
        replacements = config.getAllReplacements();
        onMobSpawn = new OnMobSpawn(replacements);

        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(onMobSpawn, this);

        // register reload command
        if (getCommand("rmsreload") != null) {
            getCommand("rmsreload").setExecutor(new ReloadCommand(this));
        }

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    // Public method to reload plugin configuration and reinitialize runtime state
    public void reloadPlugin() {
        // reload underlying config file
        config.reloadConfig();
        // refresh replacements list
        replacements = config.getAllReplacements();
        // unregister previous listener to avoid duplicates
        if (onMobSpawn != null) {
            HandlerList.unregisterAll(onMobSpawn);
        }
        // create and register new listener with updated replacements
        onMobSpawn = new OnMobSpawn(replacements);
        getServer().getPluginManager().registerEvents(onMobSpawn, this);
    }
}
