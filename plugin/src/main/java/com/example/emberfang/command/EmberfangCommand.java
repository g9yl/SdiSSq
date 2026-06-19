package com.example.emberfang.command;

import com.example.emberfang.EmberfangPlugin;
import com.example.emberfang.hook.Hooks;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.th0rgal.oraxen.api.OraxenItems;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.Stream;

/**
 * {@code /emberfang <spawn|weapon|core|info>}
 *
 * <p>Shows how to reach each plugin's API:
 * <ul>
 *   <li>{@code spawn}  — MythicBukkit API spawns the boss</li>
 *   <li>{@code weapon} — MythicMobs item manager hands out the Crucible weapon</li>
 *   <li>{@code core}   — Oraxen API hands out a custom item</li>
 * </ul>
 */
public final class EmberfangCommand implements CommandExecutor, TabCompleter {

    private static final String BOSS_ID = "EmberfangWarlord";
    private static final String WEAPON_ID = "EmberfangBlade";
    private static final String ORAXEN_CORE = "emberfang_core";

    private static final List<String> SUBS = List.of("spawn", "weapon", "core", "info");

    private final EmberfangPlugin plugin;
    private final Hooks hooks;

    public EmberfangCommand(EmberfangPlugin plugin, Hooks hooks) {
        this.plugin = plugin;
        this.hooks = hooks;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            send(sender, NamedTextColor.GOLD, "/emberfang <spawn|weapon|core|info>");
            return true;
        }
        switch (args[0].toLowerCase()) {
            case "spawn"  -> spawnBoss(sender);
            case "weapon" -> giveWeapon(sender);
            case "core"   -> giveCore(sender);
            case "info"   -> info(sender);
            default -> send(sender, NamedTextColor.RED, "Unknown subcommand: " + args[0]);
        }
        return true;
    }

    private void spawnBoss(CommandSender sender) {
        if (!(sender instanceof Player p)) {
            send(sender, NamedTextColor.RED, "Players only.");
            return;
        }
        if (!hooks.hasMythicMobs()) {
            send(p, NamedTextColor.RED, "MythicMobs is not installed.");
            return;
        }
        MythicBukkit.inst().getAPIHelper().spawnMythicMob(BOSS_ID, p.getLocation());
        send(p, NamedTextColor.GOLD, "Spawned the Emberfang Warlord.");
    }

    private void giveWeapon(CommandSender sender) {
        if (!(sender instanceof Player p)) {
            send(sender, NamedTextColor.RED, "Players only.");
            return;
        }
        if (!hooks.hasMythicMobs()) {
            send(p, NamedTextColor.RED, "MythicMobs is not installed.");
            return;
        }
        // Crucible registers its items into MythicMobs, so this works as long
        // as MythicCrucible loaded the EmberfangBlade item.
        ItemStack item = MythicBukkit.inst().getItemManager().getItemStack(WEAPON_ID);
        if (item == null) {
            send(p, NamedTextColor.RED, "Item '" + WEAPON_ID + "' not found (is MythicCrucible loaded?).");
            return;
        }
        p.getInventory().addItem(item);
        send(p, NamedTextColor.GOLD, "You received the Emberfang Blade.");
    }

    private void giveCore(CommandSender sender) {
        if (!(sender instanceof Player p)) {
            send(sender, NamedTextColor.RED, "Players only.");
            return;
        }
        if (!hooks.hasOraxen()) {
            send(p, NamedTextColor.RED, "Oraxen is not installed.");
            return;
        }
        if (!OraxenItems.exists(ORAXEN_CORE)) {
            send(p, NamedTextColor.RED, "Oraxen item '" + ORAXEN_CORE + "' not found.");
            return;
        }
        ItemStack item = OraxenItems.getItemById(ORAXEN_CORE).build();
        p.getInventory().addItem(item);
        send(p, NamedTextColor.GOLD, "You received an Emberfang Core.");
    }

    private void info(CommandSender sender) {
        send(sender, NamedTextColor.GOLD, "Emberfang integration status:");
        line(sender, "MythicMobs", hooks.hasMythicMobs());
        line(sender, "MythicCrucible", hooks.hasCrucible());
        line(sender, "ModelEngine", hooks.hasModelEngine());
        line(sender, "Oraxen", hooks.hasOraxen());
    }

    private void line(CommandSender sender, String name, boolean ok) {
        sender.sendMessage(Component.text("  " + name + ": ", NamedTextColor.GRAY)
                .append(ok ? Component.text("HOOKED", NamedTextColor.GREEN)
                           : Component.text("missing", NamedTextColor.RED)));
    }

    private void send(CommandSender sender, NamedTextColor color, String msg) {
        sender.sendMessage(Component.text(msg, color));
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command,
                                      @NotNull String alias, @NotNull String[] args) {
        if (args.length == 1) {
            String prefix = args[0].toLowerCase();
            return Stream.of("spawn", "weapon", "core", "info")
                    .filter(s -> s.startsWith(prefix))
                    .toList();
        }
        return List.of();
    }
}
