# Emberfang Pack

A worked example tying **MythicMobs + MythicCrucible + ModelEngine + Oraxen**
together on **Minecraft 26.1.2 / Java 25 (Paper)**.

It ships two things:

1. **`server-configs/`** — drop-in YAML you copy straight into your server's
   plugin folders. No compiling needed.
2. **`plugin/`** — a Gradle (Java 25) Paper plugin that hooks all four plugins'
   APIs: a `/emberfang` command, a death-broadcast listener, and a custom
   MythicMobs mechanic.

## What it builds

| Piece | Plugin | File |
|-------|--------|------|
| **Emberfang Warlord** boss (fireballs, dash, meteors, imps, enrage) | MythicMobs | `server-configs/MythicMobs/Mobs/EmberfangWarlord.yml` |
| Skill library for the boss + weapon | MythicMobs | `server-configs/MythicMobs/Skills/EmberfangSkills.yml` |
| Boss drops (weapon + Oraxen core + exp) | MythicMobs | `server-configs/MythicMobs/DropTables/EmberfangDrops.yml` |
| **Emberfang Blade** weapon (right-click nova, ignite on hit) | MythicCrucible | `server-configs/MythicCrucible/Items/EmberfangBlade.yml` |
| Boss 3D model (instructions — `.bbmodel` is binary) | ModelEngine | `server-configs/ModelEngine/README.md` |
| **Emberfang Core** + cosmetic blade items | Oraxen | `server-configs/Oraxen/items/emberfang.yml` |
| `/emberfang spawn\|weapon\|core\|info`, death rewards, `emberfangnova` mechanic | Java plugin | `plugin/` |

## Install (server side)

Copy the `server-configs` subfolders into your matching plugin data folders:

```
server-configs/MythicMobs/*      ->  plugins/MythicMobs/
server-configs/MythicCrucible/*  ->  plugins/MythicCrucible/
server-configs/Oraxen/items/*    ->  plugins/Oraxen/items/
```

Then add the ModelEngine blueprint (`server-configs/ModelEngine/README.md`),
add the two Oraxen textures, and run `/mm reload`, `/oraxen reload all`,
`/meg reload`.

## Build the Java plugin

```bash
cd plugin
./gradlew build      # outputs build/libs/EmberfangPack-1.0.0.jar
```

> Requires **JDK 25**. The Gradle toolchain will auto-provision one (via the
> foojay resolver) if it isn't already installed.

### Pin your versions

`plugin/gradle.properties` holds the dependency versions. **Set them to the
exact plugin jars you run** — the defaults target 26.1.2/Java 25 but plugin
builds move fast. If `paper-api:26.1.2-R0.1-SNAPSHOT` doesn't resolve, switch to
`paperweight-userdev` with the dev bundle `26.1.2.build.67-stable`.

## Version notes (bleeding edge)

Because 26.1.2 + Java 25 are very new, a few things are version-sensitive and
flagged in-file with comments:

- Oraxen item field `itemname` vs `displayname`.
- MythicMobs `mobvariableequals` enrage gate (alt: `variableinscope`).
- ModelEngine mechanic ids (`model`/`state`) and animation state names.
- MythicMobs custom-mechanic registration signature.
- `plugin.yml` `api-version` (`1.21` vs `26.1`).
