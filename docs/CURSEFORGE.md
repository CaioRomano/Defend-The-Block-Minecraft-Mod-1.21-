# CurseForge project page — copy

Ready-to-use text for the project's page on CurseForge. Everything below is
written to be pasted into the Author Portal: each section says which field it
belongs to.

Keep this file in step with the mod. If a number changes in `DtbConfig.java`,
it changes here too — a project page that lies about its own defaults is the
kind of thing that gets reported.

---

## Field: Project name

```
Defend The Block
```

## Field: Summary

CurseForge caps the summary at a short line and shows it in search results and
on cards, so it has to stand on its own:

```
Place one block, and every third night a horde marches in to tear it down. They mine, bridge, build ladders and blow holes in your walls. Build turrets, hold the line.
```

## Field: Category

Primary suggestion: **Adventure and RPG**. Secondary, if the portal allows more
than one: **Mobs** (the siege AI is the centrepiece) and **Server Utility**
(it runs headless and is configurable end to end).

## Field: License

**Apache License 2.0** — matches the `LICENSE` file in the repository and the
`license` field in `fabric.mod.json`.

## Field: Source / Issues

```
https://github.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-
```

## Field: Logo

Upload **`docs/curseforge/logo.png`** — 400x400, exactly 1:1, which is what the
Author Portal requires. It is the Nexus emblem blown up with nearest neighbor,
over the mod's own dark palette.

It is generated, not drawn by hand. Change the Nexus texture and the logo is one
command behind it:

```bash
python3 tools/generate_logo.py
```

Two decisions worth knowing before you touch it. The logo uses the **inner
crop** of the texture rather than the whole block, because the block's lit bevel
only runs along the top and left — correct pixel art at 16px, but a crooked "L"
when blown up 24 times. The frame you see is rebuilt here as four symmetric
corner brackets. And there is **no text in it**: CurseForge shows the logo at
around 64px in listings, where a mod name would be an unreadable smudge.

---

## Field: Description (the page body)

Paste everything from here down. The portal's editor accepts pasted rich text,
so headings and lists survive the paste.

**No markdown tables in the body below, on purpose.** Pipe tables are a GitHub
extension, not core markdown, and the CurseForge editor did not render them
when this page was first pasted in. So the turret tier stats are a fixed-width
code block — which lines the columns up without needing a table parser — and
everything else that was a table is a list. If a later version of the editor
does handle tables, converting back is easy; leave it as is until you have
seen it work in the live preview, because the failure mode is a wall of pipe
characters on a public page.

**About the images.** The Crafting section links straight to the PNGs on the
`main` branch through raw.githubusercontent.com, so there is no path to swap.
Renaming or deleting those files, or making the repository private, breaks the
images on the public page. If the CurseForge preview does not show them, upload
`docs/images/craft_*.png` to the project's Images tab and use those URLs.

---

# Defend The Block

**Place the Nexus. Survive every third night.**

Defend The Block turns Minecraft into a wave survival mode without taking you out of the open world you already know. You craft and place a single block — the **Nexus**. From that moment on, every three days a horde of hostile mobs spawns around it and marches in with one goal: tearing it down.

These are not the usual dumb mobs. They **mine** through your wall, **blow up** whatever blocks the way, **build ladders** to climb what you built, **bridge** across gaps if you hide the Nexus up high, and **dig a staircase down** if you bury it. The days are yours to prepare. The nights are yours to hold the line.

## What makes it different

**The horde has no fixed size.** There is no "kill ten and the night is over". Mobs spawn continuously from dusk to dawn; the only brake is a cap on how many are alive at once. One dies, another spawns. The night ends when the sun comes up, not when a counter runs out.

**Difficulty grows on three separate ramps.** The alive cap climbs from 10 on the first invasion to 100 at the top. Health reaches 3x, damage 2x, and armour quality walks from leather through gold and iron to diamond, with enchanted pieces appearing from invasion 4. The three ramps finish close together on purpose — the cap exists so the server can cope, not to make the game impossible.

**Walling in the Nexus actually works.** A mob outside a wall does not push damage through it; there has to be a clear line to the block. Cover becomes the obstacle to break instead. It buys time, not immunity — they will mine it, blow it up, or walk around it — but the most obvious defence in the game is a real defence.

**The horde adapts to the shape of your base.** Build a tower and the ladder-builders get far more common. Dig a bunker and the sappers do, and one of them starts cutting a descending staircase towards you. Opening a way is the privilege of a single mob, though, not of the whole horde: kill whoever is working and the passage closes.

**Your yard is safe by default.** Nothing hostile spawns within four chunks of the Nexus — measured as a sphere, so the protection ends vertically and the caves below you are still mob territory. Anything near the Nexus marched in from outside.

## Arrow turrets

A crossbow on a tripod that turns to its target and fires on its own. Five material tiers, from wooden to emerald, and **range climbs steeply** between them on purpose: it is the attribute that changes the turret's role. A wooden one covers the Nexus surroundings; an emerald one is artillery.

```
Tier     Damage  Range  Reload  Health  Magazine
-------  ------  -----  ------  ------  --------
Wooden      2.0     14    2.0s      20        64
Iron        3.0     21    1.6s      30        96
Golden      4.0     28    1.2s      40       128
Diamond     5.5     36    0.8s      55       192
Emerald     7.0     46    0.5s      75       256
```

Upgrading is **per unit**: every correct material you click in counts as one point, and the turret levels up on its own once it reaches the total. You never need it all in hand at once.

Punching a turret picks it up as an item **carrying its tier, enchantments, modules, upgrade progress and current health** — repositioning your investment is cheap. Letting the horde destroy it is not: what drops on death comes back blank.

## Nine turret modules, two per turret

Tier raises everything at once, so it offers no choice — two emerald turrets are identical. **Modules** exist for the opposite reason: each touches one attribute, and every turret accepts **at most two types**. That cap is what turns the system into a decision.

- **Range** — +15% range per grade, up to 3 grades
- **Damage** — +20% arrow damage per grade, up to 3
- **Fortitude** — +25% turret max health per grade, up to 3
- **Rate of Fire** — −15% reload time per grade, up to 3
- **Quiver** — +50% magazine capacity per grade, up to 3
- **Volley** — +1 arrow per shot at no extra ammo cost, up to 2 grades
- **Scavenger** — +20% chance to spend no arrow per grade, up to 3
- **Frost** — arrows apply Slowness, up to 3 grades
- **Venom** — arrows apply Poison, up to 3 grades

Grades are not separate items: apply the same book again to raise the grade, up to that module's maximum. One recipe per module type, not one per combination. Picked the wrong pair? A **grindstone** strips every module and frees the slots.

Range plus rate of fire makes support artillery. Damage plus venom makes an execution post. Quiver plus scavenger barely ever needs resupplying.

## Crafting

Everything is crafted at a normal table, and **every recipe shows up in the vanilla recipe book** — no wiki tab-hopping.

**Nexus Block** — the one block the whole mod is about.

```
O D O      O = Obsidian
D E D      D = Diamond
O D O      E = Eye of Ender
```

![Nexus Block recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_nexus_block.png)

**Arrow Turret** — starts at wooden tier; feed it iron, gold, diamond and emerald to climb.

```
  C        C = Crossbow
I R I      R = Block of Redstone
I I I      I = Iron Ingot
```

![Arrow Turret recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_arrow_turret.png)

**Gathering Totem** — pulls every player carrying one to the Nexus. 30s cooldown.

```
G E G      G = Gold Ingot
G P G      E = Emerald
  G        P = Ender Pearl
```

![Gathering Totem recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_gathering_totem.png)

**The nine module books** all take **one book in the centre**.

**Range** — 3x spyglass (top and sides) + ender pearl below

![Range module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_range.png)

**Damage** — 2x flint (top and bottom) + 2x diamond (sides)

![Damage module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_damage.png)

**Fortitude** — 3x block of iron (top and sides) + obsidian below

![Fortitude module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_fortitude.png)

**Rate of Fire** — 3x block of redstone (top and sides) + block of quartz below

![Rate of Fire module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_rapid.png)

**Quiver** — leather above + 2x arrow (sides) + chest below

![Quiver module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_quiver.png)

**Volley** — 5x arrow (top row and sides) + dispenser below

![Volley module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_volley.png)

**Scavenger** — hopper above + 2x emerald (sides) + feather below

![Scavenger module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_scavenger.png)

**Frost** — 2x blue ice (top and bottom) + 2x packed ice (sides)

![Frost module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_frost.png)

**Venom** — 2x spider eye (top and bottom) + 2x fermented spider eye (sides)

![Venom module recipe](https://raw.githubusercontent.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-/main/docs/images/craft_turret_module_venom.png)

Mob eggs for the special zombies exist in the creative tab for testing, and have no recipe on purpose.

## The rhythm of a campaign

Placing the Nexus does not throw an invasion at you that same night — you get three in-game days to prepare. From then on the rhythm holds: **one invasion every three days**, with two quiet nights in between to rebuild, mine and repair. An on-screen warning each dawn tells you how many days remain, and the side panel carries the countdown along with how many days you have been alive and how many invasions you have survived.

The Nexus is **repairable**: a diamond in hand, clicked on the block, restores 20 health. It only works between invasions — mid-siege the horde takes 3 health per hit while one diamond gives back 20, and that maths makes the Nexus immortal for anyone with a stash. That is what the peaceful days are for.

At dawn, everything the horde built — pillars, bridges, ladders, webs — is swept away with no drops, and loot is scattered around the Nexus for the night survived. The world does not fill up with rubble invasion after invasion.

## A note on the world-deletion mode

This mod has a mode where defeat **deletes the world folder**: the Nexus falls, every player is kicked, the server shuts down, and the save is gone with no undo.

**It ships turned off.** By default, defeat shows the message and ends the campaign; your world stays exactly where it is. If you want the real wager, you turn it on yourself in the config, knowing what it does. It is a single boolean, and the mod will not ask again when the moment comes — so flip it only on a world you accept losing.

## Requirements

- **Minecraft 1.20.1** — Fabric Loader + Fabric API, Java 17 or newer
- **Minecraft 1.21.1** — Fabric Loader + Fabric API, Java 21 or newer

**Fabric API is required.** Each Minecraft version has its own jar — download the one matching your installation. Works in single player and on dedicated servers alike; on a server, invasions run whether or not a player is online, because the chunks around the Nexus stay loaded.

## Configuration

Everything lives in `config/defendtheblock.json`, created on first launch. **68 options**, from Nexus health and the repair rate to the spawn ring radius and the individual chance of every zombie ability. Plain JSON: edit, save, and restart the world.

Useful starting points:

- `{ "deleteWorldOnNexusDestroyed": true }` — the all-in mode described above.
- `{ "maxConcurrentInvaders": 40, "concurrentInvadersPerWave": 2 }` — for a server that cannot cope with the late nights.
- `{ "gracePeriodDays": 0, "baseConcurrentInvaders": 20 }` — more difficulty from the very start.

## Known limitation

On **1.21**, the **Punch** and **Piercing** enchantments applied to a turret have no effect, because 1.20.5 started deriving them from the weapon item that fired the arrow. The other four (Power, Flame, Multishot, Quick Charge) work normally, and on 1.20.1 all six do. The mod's own modules are not affected.

## Source and licence

Open source under the **Apache License 2.0**. Full documentation, the complete configuration reference and the development log live in the repository:

https://github.com/CaioRomano/Defend-The-Block-Minecraft-Mod-1.21-

Bug reports and suggestions are welcome in the issue tracker there.

---

## Still to prepare by hand

The page text above is finished; these are the parts that need you, not a file:

- **Check the twelve crafting images in the preview** before publishing. They
  are the only images on the page: everything else is carried by the text.
- **The two jars**, built with `./gradlew buildAll`, uploaded one per Minecraft
  version with the matching game version tagged on each file.
