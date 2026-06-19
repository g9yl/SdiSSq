package com.example.emberfang;

import com.example.emberfang.command.EmberfangCommand;
import com.example.emberfang.hook.Hooks;
import com.example.emberfang.listener.EmberfangListener;
import com.example.emberfang.mechanic.EmberfangNovaMechanic;
import io.lumine.mythic.bukkit.events.MythicMechanicLoadEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Entry point for the Emberfang integration pack.
 *
 * <p>Ties together four plugins:
 * <ul>
 *   <li>MythicMobs    — spawns the boss, casts skills, supplies items</li>
 *   <li>MythicCrucible— the boss weapon (reached through MythicMobs' item manager)</li>
 *   <li>ModelEngine   — the boss model (applied via the MythicMobs {@code model} mechanic)</li>
 *   <li>Oraxen        — the custom drop/ingredient items</li>
 * </ul>
 * Every hook is optional: missing plugins are detected at enable time and the
 * relevant features simply stay dormant.
 */
public final class EmberfangPlugin extends JavaPlugin implements Listener {

    private Hooks hooks;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.hooks = new Hooks(this);
        hooks.detectAll();

        // Command
        PluginCommand command = getCommand("emberfang");
        if (command != null) {
            EmberfangCommand executor = new EmberfangCommand(this, hooks);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }

        // Gameplay listeners (death broadcast, rewards, ...)
        Bukkit.getPluginManager().registerEvents(new EmberfangListener(this, hooks), this);

        // Register the custom MythicMobs mechanic `emberfangnova` — only if
        // MythicMobs is present, otherwise the event class wouldn't be loadable.
        if (hooks.hasMythicMobs()) {
            Bukkit.getPluginManager().registerEvents(this, this);
            getLogger().info("Custom MythicMobs mechanic registered: emberfangnova{...}");
        }

        getLogger().info("EmberfangPack enabled on Minecraft " + Bukkit.getMinecraftVersion()
                + " (Java " + Runtime.version().feature() + ").");
    }

    /**
     * Registers our {@code emberfangnova} mechanic when MythicMobs parses a skill
     * line that uses it. Demonstrates extending MythicMobs through its API.
     */
    @EventHandler
    public void onMechanicLoad(MythicMechanicLoadEvent event) {
        if (event.getMechanicName().equalsIgnoreCase("emberfangnova")) {
            event.register(new EmberfangNovaMechanic(event.getConfig()));
        }
    }

    public Hooks hooks() {
        return hooks;
    }
}
