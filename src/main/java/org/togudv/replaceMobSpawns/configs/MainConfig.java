package org.togudv.replaceMobSpawns.configs;

import org.bukkit.Material;
import org.bukkit.block.BlockType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Mob;
import org.bukkit.plugin.java.JavaPlugin;
import org.togudv.replaceMobSpawns.listeners.OnMobSpawn;
import org.togudv.replaceMobSpawns.replacements.Replacement;

import java.lang.module.Configuration;
import java.util.ArrayList;
import java.util.List;

public class MainConfig extends ConfigAccessor{

    public MainConfig(JavaPlugin plugin) {
        super(plugin, "config.yml");
    }

    public List<Replacement> getAllReplacements() {
        List<Replacement> replacements = new ArrayList<>();
        ConfigurationSection section = getConfig().getConfigurationSection("replacements");
        if(section == null) return replacements;

        for (String key : section.getKeys(false)) {
            ConfigurationSection sec = section.getConfigurationSection(key);
            assert sec != null;
            Double chance = sec.getDouble("chance");
            EntityType mobReplacement = EntityType.valueOf(sec.getString("replacement"));
            EntityType mobReplace = EntityType.valueOf(sec.getString("replaced"));

            List<Material> blocks = new ArrayList<>();
            for(String blockStr : sec.getStringList("blocks")) {
                blocks.add(Material.valueOf(blockStr));
            }

            Replacement replacement = new Replacement(key, chance, mobReplacement, mobReplace, blocks);
            replacements.add(replacement);
        }
        return replacements;
    }

}
