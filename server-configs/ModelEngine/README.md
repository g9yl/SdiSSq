# ModelEngine — Emberfang Warlord model

ModelEngine models are **binary Blockbench (`.bbmodel`) files**, so they can't be
generated as text here. This folder documents exactly what the configs expect so
you can build (or commission) the model and drop it in.

## 1. Where the model goes

```
/plugins/ModelEngine/blueprints/emberfang_warlord.bbmodel
```

After adding it, run `/meg reload` (or restart) and confirm the blueprint loads
with `/meg list`.

## 2. Required blueprint id

The skills call `model{mid=emberfang_warlord}`, so the blueprint **id must be**:

```
emberfang_warlord
```

(The id is the file name without extension by default.)

## 3. Required animation states

`EmberfangSkills.yml` plays these animation states with the `state` mechanic.
Your Blockbench model must define animations with **exactly these names**:

| State name | Triggered by            | Suggested feel            |
|------------|-------------------------|---------------------------|
| `idle`     | default / looping       | breathing, idle stance    |
| `cast`     | fireball volley         | raise arm, charge fire    |
| `dash`     | flame dash              | lunge forward             |
| `summon`   | summon imps             | slam ground / roar        |
| `enrage`   | < 30% HP                | flare up, aggressive pose  |

If you rename them in Blockbench, update the `s=` values in
`../MythicMobs/Skills/EmberfangSkills.yml` to match.

## 4. Hitbox / scale

Set the model's hitbox in Blockbench (ModelEngine plugin) to roughly match a
2-block-tall boss. The underlying MythicMobs entity is a `WITHER_SKELETON`
(see `../MythicMobs/Mobs/EmberfangWarlord.yml`); the ModelEngine model replaces
its visual appearance.

## 5. Building from a Java plugin (optional)

The Java plugin in `/plugin` only **detects** ModelEngine; the model is applied
through the MythicMobs `model` mechanic. If you later want to attach/swap models
in code, use `com.ticxo.modelengine.api.ModelEngineAPI` and add ModelEngine's
jar to `plugin/libs/` (see `plugin/build.gradle.kts`).
