
AFKRoom Plugin v2.0.0
Developer: JWOOB
Minecraft Version: 1.20 – 1.21+
Platform: Spigot / Paper

==================================================
DESCRIPTION
==================================================
AFKRoom is an advanced AFK (Away From Keyboard) management plugin for Minecraft servers.
It is designed to reward inactive players in a controlled, fair, and highly configurable way.

The plugin includes AFK detection, economy rewards, ranks, quests, daily rewards,
leaderboards, shops, parties, achievements, and continuous AFK rewards.
All systems are modular and can be enabled or disabled independently.

==================================================
CORE SYSTEMS OVERVIEW
==================================================

AFK Detection System
- Automatic AFK detection based on movement and rotation
- Anti-abuse system to prevent fake movements
- Auto-AFK mode
- Maximum AFK duration limits
- Optional kick on repeated abuse

Reward & Economy System
- Per-minute AFK coin rewards
- Rank-based multipliers
- VIP & Premium multipliers
- Party reward bonuses
- Continuous AFK milestone rewards
- Full admin coin management

Ranking System
- 6 configurable ranks
- Automatic rank promotion
- Coin multipliers per rank
- Rank perks and shop restrictions

Daily Rewards System
- 7-day streak-based rewards
- Increasing rewards
- Automatic daily reset
- Streak bonus support

Quest System
- Daily quests
- Multiple quest types:
    * AFK time
    * Earn coins
    * Shop purchases
- Progress tracking and rewards

Shop System
- GUI-based AFK shop
- Buy items, commands, and boosters
- Rank-based access
- Cooldowns and purchase limits

Leaderboard System
- Coins leaderboard
- AFK time leaderboard
- Daily streak leaderboard
- Automatic updates

Continuous Rewards System
- Rewards after long uninterrupted AFK sessions
- Coin rewards, command rewards, or both
- Fully configurable intervals

==================================================
COMMANDS
==================================================

Main Commands Table:

Command                    | Description                                  | Permission
---------------------------|----------------------------------------------|-------------------------
/afk                       | Toggle AFK status                             | afkroom.afk
/afkshop                  | Open AFK shop GUI                             | afkroom.shop
/afkrank                  | View your AFK rank                            | afkroom.rank
/afkquest                 | View daily AFK quests                        | afkroom.quest
/afkdaily                 | Claim daily reward                           | afkroom.daily
/afkleaderboard           | View AFK leaderboard                         | afkroom.leaderboard

Admin Commands:

Command                                   | Description                       | Permission
------------------------------------------|-----------------------------------|----------------
/afk reload                               | Reload configuration              | afk.admin
/afk coins <player>                      | Check player coins                | afk.admin
/afk set <player> <amount>               | Set player coins                  | afk.admin
/afk add <player> <amount>               | Add coins to player               | afk.admin
/afk remove <player> <amount>            | Remove coins from player          | afk.admin

==================================================
PERMISSIONS
==================================================

Basic Permissions:
afkroom.afk              - Toggle AFK mode
afkroom.shop             - Access AFK shop
afkroom.rank             - View AFK rank
afkroom.quest            - View quests
afkroom.daily            - Claim daily rewards
afkroom.leaderboard      - View leaderboard

Admin Permissions:
afk.admin                - Full admin access
afkroom.bypass.maxtime   - Bypass max AFK time limit

Special Permissions:
afkroom.vip              - VIP reward multiplier (1.5x)
afkroom.premium          - Premium reward multiplier (2.0x)

==================================================
CONTINUOUS REWARDS
==================================================
- Rewards players for staying AFK continuously
- Triggered after a configurable number of minutes
- Reward types:
    * COINS
    * COMMANDS
    * BOTH

Example rewards:
- Coins added directly to AFK economy
- Console commands executed automatically

==================================================
DATABASE SUPPORT
==================================================
Supported databases:
- SQLite (default)
- MySQL

Stored data includes:
- Player UUID
- Coin balance
- Total AFK time
- Rank
- Daily reward streak
- Transaction history

==================================================
LANGUAGE & PLACEHOLDERS
==================================================
All messages are configurable via language.yml.

PlaceholderAPI placeholders:
%afkroom_coins%
%afkroom_rank%
%afkroom_isafk%
%afkroom_total_time%
%afkroom_streak%

==================================================
INSTALLATION
==================================================
1. Place the plugin JAR into the plugins folder
2. Start the server
3. Edit config.yml and language.yml
4. Use /afk reload to apply changes

==================================================
PERFORMANCE & OPTIMIZATION
==================================================
- Async database operations
- Optimized schedulers
- Cached player data
- Minimal server performance impact

==================================================
LICENSE
==================================================
MIT License

==================================================
MADE WITH ❤️ BY JWOOB
==================================================
