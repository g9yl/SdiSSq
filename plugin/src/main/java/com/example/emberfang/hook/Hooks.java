package com.example.emberfang.hook;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

/**
 * Detects which of the four integration plugins are present and enabled.
 * Each {@code has*} flag gates the feature that depends on it, so the pack
 * degrades gracefully when a plugin is missing.
 */
public final class Hooks {

    private final Plugin plugin;

    private boolean mythicMobs;
    private boolean crucible;
    private boolean modelEngine;
    private boolean oraxen;

    public Hooks(Plugin plugin) {
        this.plugin = plugin;
    }

    public void detectAll() {
        mythicMobs  = isEnabled("MythicMobs");
        crucible    = isEnabled("MythicCrucible");
        modelEngine = isEnabled("ModelEngine");
        oraxen      = isEnabled("Oraxen");

        plugin.getLogger().info("Integration hooks:");
        log("MythicMobs", mythicMobs);
        log("MythicCrucible", crucible);
        log("ModelEngine", modelEngine);
        log("Oraxen", oraxen);
    }

    private boolean isEnabled(String name) {
        Plugin p = Bukkit.getPluginManager().getPlugin(name);
        return p != null && p.isEnabled();
    }

    private void log(String name, boolean present) {
        plugin.getLogger().info("  - " + name + ": " + (present ? "HOOKED" : "not found"));
    }

    public boolean hasMythicMobs()  { return mythicMobs; }
    public boolean hasCrucible()    { return crucible; }
    public boolean hasModelEngine() { return modelEngine; }
    public boolean hasOraxen()      { return oraxen; }
}
