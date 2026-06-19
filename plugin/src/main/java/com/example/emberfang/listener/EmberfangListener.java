package com.example.emberfang.listener;

import com.example.emberfang.EmberfangPlugin;
import com.example.emberfang.hook.Hooks;
import io.lumine.mythic.bukkit.events.MythicMobDeathEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Reacts to Emberfang gameplay events. Currently: announces the Warlord's death
 * and plays a flourish for the slayer. A natural place to hand out extra rewards
 * (Oraxen items, Crucible gear, ...).
 */
public final class EmberfangListener implements Listener {

    private static final String BOSS_ID = "EmberfangWarlord";

    private final EmberfangPlugin plugin;
    private final Hooks hooks;

    public EmberfangListener(EmberfangPlugin plugin, Hooks hooks) {
        this.plugin = plugin;
        this.hooks = hooks;
    }

    @EventHandler
    public void onMythicDeath(MythicMobDeathEvent event) {
        if (!event.getMobType().getInternalName().equalsIgnoreCase(BOSS_ID)) {
            return;
        }

        if (plugin.getConfig().getBoolean("emberfang.broadcast-on-death", true)) {
            Bukkit.broadcast(Component.text("The ", NamedTextColor.GOLD)
                    .append(Component.text("Emberfang Warlord", NamedTextColor.RED))
                    .append(Component.text(" has been slain!", NamedTextColor.GOLD)));
        }

        if (event.getKiller() instanceof Player p) {
            p.playSound(p.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 1f, 1f);
            // Hand out a guaranteed reward here if you like, e.g. an Oraxen item
            // via OraxenItems.getItemById("emberfang_core").build().
        }
    }
}
