package org.togudv.replaceMobSpawns.replacements;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;

import java.util.List;

public class Replacement {
    private String name;
    private double chance;
    private EntityType replacement;
    private EntityType replaced;
    private List<Material> blocks;

    public Replacement(String name, double chance, EntityType replacement, EntityType replaced, List<Material> block) {
        this.name = name;
        this.chance = chance;
        this.replacement = replacement;
        this.replaced = replaced;
        this.blocks = block;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getChance() {
        return chance;
    }

    public void setChance(double chance) {
        this.chance = chance;
    }

    public EntityType getReplacement() {
        return replacement;
    }

    public void setReplacement(EntityType replacement) {
        this.replacement = replacement;
    }

    public EntityType getReplaced() {
        return replaced;
    }

    public void setReplaced(EntityType replaced) {
        this.replaced = replaced;
    }

    public List<Material> getBlocks() {
        return blocks;
    }

    public void setBlocks(List<Material> block) {
        this.blocks = block;
    }
}
