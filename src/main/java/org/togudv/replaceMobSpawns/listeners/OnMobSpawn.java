package org.togudv.replaceMobSpawns.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.togudv.replaceMobSpawns.replacements.Replacement;

import java.util.ArrayList;
import java.util.List;

public class OnMobSpawn implements Listener {

    private List<Replacement> replacements = new ArrayList<>();

    public OnMobSpawn(List<Replacement> replacements) {
        this.replacements = replacements;
    }

    @EventHandler
    public void OnSpawn(CreatureSpawnEvent event) {
        EntityType replaced = event.getEntityType();
        if(event.getSpawnReason() != CreatureSpawnEvent.SpawnReason.NATURAL) return;
        Location loc = event.getLocation();
        Block blockBelow = loc.getBlock().getRelative(BlockFace.DOWN);

        for(Replacement replacement : replacements) {
            if(replaced.equals(replacement.getReplaced())) {
                for (Material material : replacement.getBlocks()) {
                    if(material.equals(blockBelow.getType())) {
                        if(Math.random() <= replacement.getChance()) {
                            event.setCancelled(true);
                            loc.getWorld().spawnEntity(loc, replacement.getReplacement());
                            return;
                        }
                    }
                }

            }
        }
    }
}
