package com.example.emberfang.mechanic;

import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.api.skills.SkillResult;
import io.lumine.mythic.bukkit.BukkitAdapter;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

/**
 * Custom MythicMobs mechanic: {@code emberfangnova{radius=5;damage=10}}.
 *
 * <p>Usage in a skill file:
 * <pre>
 *   - emberfangnova{radius=6;damage=12} @target
 * </pre>
 *
 * <p>NOTE: MythicMobs has changed mechanic/registration signatures between
 * versions. This targets the 5.x API ({@link ITargetedEntitySkill} +
 * {@link MythicLineConfig}). Adjust the constructor/parent interface if your
 * build differs.
 */
public final class EmberfangNovaMechanic implements ITargetedEntitySkill {

    private final double radius;
    private final double damage;

    public EmberfangNovaMechanic(MythicLineConfig config) {
        this.radius = config.getDouble(new String[]{"radius", "r"}, 5.0);
        this.damage = config.getDouble(new String[]{"damage", "d"}, 10.0);
    }

    @Override
    public SkillResult castAtEntity(SkillMetadata data, AbstractEntity target) {
        Entity bukkitTarget = BukkitAdapter.adapt(target);
        Location loc = bukkitTarget.getLocation();

        if (loc.getWorld() != null) {
            loc.getWorld().spawnParticle(Particle.FLAME, loc, 80,
                    radius / 2.0, 1.0, radius / 2.0, 0.02);
        }

        for (Entity nearby : bukkitTarget.getNearbyEntities(radius, radius, radius)) {
            if (nearby instanceof LivingEntity living) {
                living.setFireTicks(80);
                living.damage(damage);
            }
        }
        return SkillResult.SUCCESS;
    }
}
