# AFKRoom Plugin

**Version:** 2.0.0  
**Developer:** JWOOB  
**Minecraft Version:** 1.20 – 1.21+  
**Platform:** Spigot / Paper  
**License:** MIT  

---

## 📌 Description

AFKRoom is an advanced **AFK (Away From Keyboard) management plugin** for Minecraft servers.  
It rewards inactive players in a **controlled, fair, and highly configurable** way while preventing abuse.

All systems are **fully modular** and can be enabled or disabled independently.

---

## ⚙️ Core Systems Overview

### 💤 AFK Detection System
- Automatic AFK detection (movement & rotation)
- Anti-abuse system to prevent fake activity
- Auto-AFK mode
- Maximum AFK duration limits
- Optional kick on repeated abuse

### 💰 Reward & Economy System
- Per-minute AFK coin rewards
- Rank-based multipliers
- VIP & Premium multipliers
- Party reward bonuses
- Continuous AFK milestone rewards
- Full admin coin management

### 🏆 Ranking System
- 6 fully configurable ranks
- Automatic rank promotion
- Coin multipliers per rank
- Rank perks & shop restrictions

### 🎁 Daily Rewards System
- 7-day streak-based rewards
- Increasing rewards per day
- Automatic daily reset
- Streak bonus support

### 📜 Quest System
- Daily quests with multiple types:
  - AFK time
  - Earn coins
  - Shop purchases
- Progress tracking & rewards

### 🛒 Shop System
- GUI-based AFK shop
- Buy items, commands & boosters
- Rank-based access
- Cooldowns & purchase limits

### 📊 Leaderboard System
- Coins leaderboard
- AFK time leaderboard
- Daily streak leaderboard
- Automatic updates

### 🔁 Continuous Rewards System
- Rewards for long uninterrupted AFK sessions
- Reward types:
  - COINS
  - COMMANDS
  - BOTH
- Fully configurable intervals

---

## 🔧 Configuration Files

### config.yml

```yml
afk:
  detect-after-seconds: 60
  max-afk-minutes: 180
  auto-afk: true
  anti-abuse:
    enabled: true
    rotation-check: true
    movement-threshold: 0.2
    max-warnings: 3
    kick-on-abuse: true

rewards:
  coins-per-minute: 10
  continuous:
    enabled: true
    interval-minutes: 30
    reward-type: BOTH
    coins: 250
    commands:
      - "give %player% diamond 1"

multipliers:
  rank:
    default: 1.0
    iron: 1.2
    gold: 1.5
    diamond: 2.0
  vip: 1.5
  premium: 2.0

database:
  type: sqlite
  mysql:
    host: localhost
    port: 3306
    database: afkroom
    user: root
    password: password
```

---

### language.yml

```yml
prefix: "&8[&bAFKRoom&8]"

afk:
  enabled: "&aYou are now AFK."
  disabled: "&cYou are no longer AFK."
  abuse-warning: "&cAFK abuse detected!"

rewards:
  coins-earned: "&aYou earned &e%coins% &acoins for being AFK!"

daily:
  claimed: "&aDaily reward claimed!"
  already-claimed: "&cYou already claimed today reward."

errors:
  no-permission: "&cYou do not have permission."
```

---

## ⌨️ Commands

### Player Commands

| Command | Description | Permission |
|------|------------|-----------|
| /afk | Toggle AFK status | afkroom.afk |
| /afkshop | Open AFK shop GUI | afkroom.shop |
| /afkrank | View AFK rank | afkroom.rank |
| /afkquest | View daily quests | afkroom.quest |
| /afkdaily | Claim daily reward | afkroom.daily |
| /afkleaderboard | View leaderboards | afkroom.leaderboard |

### Admin Commands

| Command | Description | Permission |
|------|------------|-----------|
| /afk reload | Reload configuration | afk.admin |
| /afk coins <player> | Check player coins | afk.admin |
| /afk set <player> <amount> | Set coins | afk.admin |
| /afk add <player> <amount> | Add coins | afk.admin |
| /afk remove <player> <amount> | Remove coins | afk.admin |

---

## 🔐 Permissions

### Basic Permissions
- afkroom.afk – Toggle AFK mode
- afkroom.shop – Access AFK shop
- afkroom.rank – View rank
- afkroom.quest – View quests
- afkroom.daily – Claim daily rewards
- afkroom.leaderboard – View leaderboards

### Admin Permissions
- afk.admin – Full admin access
- afkroom.bypass.maxtime – Bypass max AFK limit

### Special Permissions
- afkroom.vip – VIP multiplier (1.5x)
- afkroom.premium – Premium multiplier (2.0x)

---

## 🗄️ Database Support

- SQLite (default)
- MySQL

Stored data:
- Player UUID
- Coin balance
- Total AFK time
- Rank
- Daily reward streak
- Transaction history

---

## 🌍 Placeholders (PlaceholderAPI)

- %afkroom_coins%
- %afkroom_rank%
- %afkroom_isafk%
- %afkroom_total_time%
- %afkroom_streak%

---

## 📦 Installation

1. Place the plugin JAR in the `plugins` folder
2. Start the server
3. Edit `config.yml` and `language.yml`
4. Run `/afk reload`

---

## 🚀 Performance & Optimization

- Async database operations
- Optimized schedulers
- Cached player data
- Minimal server performance impact

---

## ❤️ Credits

Made with love by **JWOOB**
