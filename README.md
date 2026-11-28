# Train's Tweaks
### *Tweaks you won't find anywhere else!**
**I make no guarantee any particular tweak is exclusive to Train's Tweaks*

Train's Tweaks allows users and modpack developers to overcome many hardcoded aspects of Minecraft.
With Train's Tweaks, you can take your customization of Minecraft to the next level!

For details and potential conflicts, please see [the wiki](https://github.com/Partonetrain/trains_tweaks/wiki)!

# Example use-cases
- You want to modify the chances of something random that happens in vanilla
- You're tired of losing diamonds to lava and wish they were fire-resistant like Netherite
- You want a specific mob in your pack to always spawn with full Iron armor
- You want something to happen when the player Elytra glides in a specific dimension
- You think armored wolves break the balance of a boss fight, and want to nerf them instead of removing wolf armor
- You want to reduce the power of creeper explosions

This is just a few of the things Train's Tweaks is capable of addressing.

# List of Features 
(**bold** means enabled by default)
- AttackSpeed: Properly disconnects the attack speed and block break speed attributes.
- Bee: Adds config options to Bee behavior
- **Cure**: Adds configuration options for Zombie Villager curing
- Difficulty: Adds configuration options difficulty (globally and regionally)
- Experience: Adds configuration options for the experience/level curve
- **FireResistant**: Adds item tags to make items fire/lava resistant like Netherite items are (or not)
- Goat: Adds config options for Goat mechanics and behavior
- **Horse**: Adds config options for Horse (and mobs that inherit from it) stats and behaviors, by default ensures that horse breed offspring will never have worse stats
- Interdimensional: Adds several miscellaneous options relating to dimensions and portals
- Jumpy: Properly disconnects Jump Strength attribute and Jump Boost effect, and adds some options related to mob jump behavior
- **Loot**: Adds loot functions for loot tables
- MobDrops: Adds configuration options (and optionally loot table replacements) to hardcoded mob drops
- Npc: Adds configuration options for Villager and Illager behaviors
- **Ocelot**: Makes Ocelots tameable into cats again, and makes them hunt fish to make them more interesting
- **PowderWalking**: Adds tags to let items/armor enable walking on powder snow
- Quasi: Adds config options for configuring [Quasi-Connectivity](https://minecraft.wiki/w/Tutorial:Quasi-connectivity), options to opt-in or out per-block
- **Rarity**: Lets you set [rarity](https://minecraft.wiki/w/Rarity) of items with tags
- SpawnsWith: Allows setting default mob equipment with loot tables 
- Trigger: Adds advancement triggers
- UtilityCommands: Adds option to force-enable vanilla debugging commands and adds some new commands
- **Vehicle**: Adds config options to make vehicles (boats/carts) less unwieldy 
- **Wolf**: Adds configuration options for Wolf behavior
- Xplosiv: Adds configuration options for various explosion powers
- **Yeet**: Adds configuration options for various projectiles
- Zzz: Adds configuration options relating to beds, sleeping, and respawning

# Note to pack developers
This mod is powered almost entirely by mixins! Due to the precarious nature of mixins and the large amount of vanilla code modified by Train's Tweaks, I recommend you disable this mod *first* if you come across an issue with your pack.
Only enable it after ensuring Train's Tweaks is not the source of the problem. If it *is* the source of the problem, create an issue on GitHub.
Your saves should be safe, although your datapack may not load if you use the Loot or Trigger features in them.

# Credit / Thanks
Dexterity and Clumsy effect icons are based on icons from game-icons.net. These might be replaced in the future, however.

Thanks to TelepathicGrunt and Wormbo for assisting with SpawnsWith issues and subsequent rework.
Thanks to ssblur for letting me adapt their Markdown-to-Minecraft-component code from their library Unfocused for InternetMarkdownBookFunction.

___

Need a server? Consider Shockbyte!

[![Shockbyte](https://raw.githubusercontent.com/Partonetrain/Sponsors/refs/heads/main/Shockbyte/shockbyte-banner-train.png)](https://shockbyte.com/partner/partonetrain)