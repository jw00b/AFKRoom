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
database:
  type: SQLITE
  mysql:
    host: localhost
    port: 3306
    database: afkroom
    username: root
    password: password
    pool-size: 10
  sqlite:
    file: afkdata.db

afk:
  detection:
    enabled: true
    idle-time-seconds: 300
    check-interval-ticks: 40
    movement-threshold: 0.1
    rotation-spam-threshold: 5
    rotation-window-seconds: 30
    auto-afk-enabled: true
  
  rewards:
    enabled: true
    base-coins-per-minute: 10
    max-afk-duration-minutes: 120
    stop-on-abuse: true
    vip-multiplier: 1.5
    premium-multiplier: 2.0
    party-bonus-enabled: true
    party-bonus-per-member: 0.1
  
  room:
    enabled: true
    world-name: world
    location:
      x: 0
      y: 100
      z: 0
      yaw: 0
      pitch: 0
    enable-godmode: true
    freeze-inventory: true
    disable-hunger: true
    disable-damage: true
    clear-effects-on-enter: true
    return-to-previous-location: true
  
  anti-abuse:
    enabled: true
    max-rotation-changes: 15
    detection-window-seconds: 60
    kick-on-repeated-abuse: true
    abuse-threshold: 3
    log-suspicious-activity: true

ranks:
  enabled: true
  update-interval-minutes: 5
  levels:
    1:
      name: '&7Beginner'
      required-time-hours: 0
      coin-multiplier: 1.0
      perks:
        - 'Basic AFK rewards'
    2:
      name: '&aRegular'
      required-time-hours: 10
      coin-multiplier: 1.1
      perks:
        - 'Basic AFK rewards'
        - '+10% coin bonus'
    3:
      name: '&bExperienced'
      required-time-hours: 50
      coin-multiplier: 1.25
      perks:
        - '+25% coin bonus'
        - 'Access to special shop items'
    4:
      name: '&5Expert'
      required-time-hours: 100
      coin-multiplier: 1.5
      perks:
        - '+50% coin bonus'
        - 'Daily reward bonus'
    5:
      name: '&6Master'
      required-time-hours: 250
      coin-multiplier: 2.0
      perks:
        - '+100% coin bonus'
        - 'Exclusive shop access'
        - 'Free weekly booster'
    6:
      name: '&c&lLegend'
      required-time-hours: 500
      coin-multiplier: 3.0
      perks:
        - '+200% coin bonus'
        - 'All exclusive features'
        - 'Custom AFK room'

boosters:
  enabled: true
  max-active-per-player: 3
  allow-stacking: false
  types:
    common:
      name: '&aCommon Booster'
      multiplier: 1.5
      duration-minutes: 30
      price: 1000
    rare:
      name: '&bRare Booster'
      multiplier: 2.0
      duration-minutes: 60
      price: 2500
    epic:
      name: '&5Epic Booster'
      multiplier: 3.0
      duration-minutes: 120
      price: 5000
    legendary:
      name: '&6&lLegendary Booster'
      multiplier: 5.0
      duration-minutes: 180
      price: 10000

quests:
  enabled: true
  reset-interval: DAILY
  daily-quests:
    afk_1hour:
      name: 'AFK for 1 hour'
      description: 'Stay AFK for 60 minutes'
      type: AFK_TIME
      target: 60
      reward-coins: 500
      reward-commands:
        - 'give {player} diamond 1'
    earn_500coins:
      name: 'Earn 500 coins'
      description: 'Earn 500 AFK coins'
      type: EARN_COINS
      target: 500
      reward-coins: 100
    shop_purchase:
      name: 'Make a purchase'
      description: 'Buy something from the shop'
      type: SHOP_PURCHASE
      target: 1
      reward-coins: 200

daily-rewards:
  enabled: true
  reset-hour: 0
  streak-bonus-enabled: true
  rewards:
    day1:
      coins: 100
      commands:
        - 'give {player} diamond 1'
    day2:
      coins: 150
      commands:
        - 'give {player} diamond 2'
    day3:
      coins: 200
      commands:
        - 'give {player} emerald 1'
    day4:
      coins: 300
      commands:
        - 'give {player} diamond 3'
    day5:
      coins: 400
      commands:
        - 'give {player} emerald 2'
    day6:
      coins: 500
      commands:
        - 'give {player} diamond 5'
    day7:
      coins: 1000
      commands:
        - 'give {player} diamond 10'
        - 'give {player} emerald 5'

leaderboard:
  enabled: true
  update-interval-minutes: 10
  display-top: 10
  types:
    - TOTAL_COINS
    - TOTAL_TIME
    - CURRENT_STREAK

party:
  enabled: true
  max-members: 5
  share-rewards: true
  bonus-per-member: 0.1
  require-all-afk: false

achievements:
  enabled: true
  list:
    first_afk:
      name: 'First Time AFK'
      description: 'Go AFK for the first time'
      reward-coins: 50
    afk_10hours:
      name: 'Dedicated AFKer'
      description: 'AFK for 10 hours total'
      reward-coins: 500
    afk_100hours:
      name: 'AFK Master'
      description: 'AFK for 100 hours total'
      reward-coins: 5000
    millionaire:
      name: 'Millionaire'
      description: 'Earn 1,000,000 AFK coins'
      reward-coins: 10000

auto-sell:
  enabled: true
  interval-minutes: 30
  items:
    COBBLESTONE:
      price-per-item: 1
    DIRT:
      price-per-item: 1
    STONE:
      price-per-item: 2

notifications:
  enabled: true
  actionbar-updates: true
  boss-bar-enabled: true
  boss-bar-color: YELLOW
  boss-bar-style: SOLID
  sound-on-reward: true
  sound-type: ENTITY_PLAYER_LEVELUP

continuous-rewards:
  enabled: false
  required-minutes: 300
  reward-amount: 5000
  check-interval-ticks: 1200
  execute-commands: false
  commands:
    - 'give {player} diamond 10'

placeholders:
  enabled: true

settings:
  debug-mode: false
  metrics-enabled: true
  auto-save-interval-minutes: 5
  language: en
  date-format: 'yyyy-MM-dd HH:mm:ss'
  number-format: '#,###'
```

---

### language.yml

```yml
prefix: '&8[&6AFK&eRoom&8]&r '

afk:
  enter: '&7You are now AFK. Teleporting to AFK room...'
  exit: '&7Welcome back! Teleporting to your previous location...'
  auto-enter: '&7You have been automatically marked as AFK due to inactivity.'
  already-afk: '&cYou are already AFK!'
  not-afk: '&cYou are not AFK!'
  
rewards:
  earned: '&a+{amount} AFK Coins &8(&7Total: {total}&8)'
  multiplier-active: '&e&l⚡ &6{multiplier}x multiplier active!'
  max-duration-reached: '&cYou have reached the maximum AFK duration. Rewards paused.'
  
shop:
  opened: '&aOpened AFK Shop'
  disabled: '&cThe shop is currently disabled!'
  insufficient-funds: '&cYou need &e{required} &cmore coins!'
  purchase-success: '&aPurchased &e{item}&a!'
  purchase-cancelled: '&cPurchase cancelled.'
  item-on-cooldown: '&cThis item is on cooldown for &e{time}&c!'
  insufficient-rank: '&cYou need rank &e{rank} &cto purchase this!'
  stock-depleted: '&cThis item is out of stock!'
  category-selected: '&aViewing category: &e{category}'
  
admin:
  reload: '&aConfiguration reloaded successfully!'
  reload-error: '&cError reloading configuration. Check console.'
  coins-check: '&e{player} &7has &e{coins} &7coins'
  coins-set: '&aSet &e{player}''s &acoins to &e{amount}'
  coins-add: '&aAdded &e{amount} &acoins to &e{player}'
  coins-remove: '&aRemoved &e{amount} &acoins from &e{player}'
  stats-header: '&8&m----------&r &6AFK Stats: {player} &8&m----------'
  stats-coins: '&7Coins: &e{coins}'
  stats-total-time: '&7Total AFK Time: &e{time}'
  stats-rank: '&7Rank: {rank}'
  stats-multiplier: '&7Current Multiplier: &e{multiplier}x'
  player-not-found: '&cPlayer not found!'
  invalid-amount: '&cInvalid amount!'
  
config:
  shop-toggled: '&aShop system toggled!'
  vault-toggled: '&aEconomy system toggled!'
  category-toggled: '&aCategory toggled!'
  reloaded: '&aConfiguration file &e{file} &areloaded!'
  saved: '&aConfiguration saved!'
  value-set: '&aSet &e{key} &ato &e{value}'
  value-get: '&e{key}&7: &e{value}'
  invalid-key: '&cInvalid configuration key!'
  list-header: '&8&m----------&r &6Configuration &8&m----------'
  
anti-abuse:
  warning: '&cMacro-like behavior detected! AFK rewards paused.'
  kick: '&cKicked for repeated AFK abuse attempts.'
  suspicious-logged: '&e&lWARNING: &7Suspicious activity logged for review.'
  
ranks:
  current: '&7Your current rank: {rank}'
  progress: '&7Progress to next rank: &e{progress}%'
  time-required: '&7Time required: &e{time}'
  levelup: '&a&l✦ RANK UP! &7You are now {rank}&7!'
  perks-header: '&7Perks:'
  perk-line: '&8• &e{perk}'
  
boosters:
  activated: '&a&l⚡ Booster activated! &e{multiplier}x &7for &e{duration}'
  expired: '&cYour &e{type} &cbooster has expired.'
  already-active: '&cYou already have a booster active!'
  stacking-disabled: '&cBooster stacking is disabled!'
  max-active-reached: '&cYou have reached the maximum number of active boosters!'
  list-header: '&8&m----------&r &6Active Boosters &8&m----------'
  list-entry: '&e{type} &8- &7{multiplier}x &8- &7{time-left} remaining'
  no-active: '&7You have no active boosters.'
  
quests:
  header: '&8&m----------&r &6Daily Quests &8&m----------'
  entry: '&e{name} &8- &7{progress}/{target}'
  description: '&7{description}'
  reward: '&aReward: &e{coins} coins'
  completed: '&a&l✓ COMPLETED'
  progress-update: '&7Quest progress: &e{name} &8- &7{progress}/{target}'
  completed-notification: '&a&l✓ Quest completed! &e{name}'
  reward-claimed: '&aQuest reward claimed: &e+{coins} coins'
  all-completed: '&a&lAll daily quests completed! Great job!'
  reset: '&7Daily quests have been reset.'
  
daily-rewards:
  claimed: '&a&l✓ Daily reward claimed! &e+{coins} coins'
  already-claimed: '&cYou have already claimed your daily reward!'
  streak: '&7Login streak: &e{streak} days'
  streak-bonus: '&a&l⚡ Streak bonus: &e+{bonus}%'
  next-reward: '&7Next reward available in: &e{time}'
  streak-lost: '&cYour login streak has been reset due to inactivity.'
  
leaderboard:
  header: '&8&m----------&r &6AFK Leaderboard &8&m----------'
  type-coins: '&e&lTop AFK Earners'
  type-time: '&e&lTop AFK Time'
  type-streak: '&e&lTop Login Streaks'
  entry: '&7#{position} &e{player} &8- &7{value}'
  your-position: '&7Your position: &e#{position}'
  not-ranked: '&7You are not ranked yet.'
  
party:
  created: '&aParty created!'
  disbanded: '&cParty disbanded.'
  invited: '&aYou invited &e{player} &ato your party.'
  invite-received: '&e{player} &7invited you to their party. &a&l[ACCEPT]'
  joined: '&e{player} &ajoined the party!'
  left: '&e{player} &cleft the party.'
  kicked: '&cYou were kicked from the party.'
  not-in-party: '&cYou are not in a party!'
  already-in-party: '&cThat player is already in a party!'
  party-full: '&cYour party is full!'
  bonus-active: '&a&l⚡ Party bonus active! &e+{bonus}% &7per member'
  
achievements:
  unlocked: '&a&l✦ Achievement Unlocked! &e{name}'
  description: '&7{description}'
  reward: '&aReward: &e+{coins} coins'
  progress: '&7Progress: &e{progress}/{target}'
  list-header: '&8&m----------&r &6Achievements &8&m----------'
  list-entry-locked: '&7{name} &8- &c&l✗ LOCKED'
  list-entry-unlocked: '&e{name} &8- &a&l✓ UNLOCKED'
  
auto-sell:
  sold: '&aAuto-sold items for &e{amount} coins&a!'
  nothing-to-sell: '&7No items to auto-sell.'
  enabled: '&aAuto-sell enabled!'
  disabled: '&cAuto-sell disabled.'
  
notifications:
  coins-earned: '&a+{amount} coins'
  time-afk: '&7AFK: &e{time}'
  multiplier: '&e{multiplier}x'
  
errors:
  no-permission: '&cYou do not have permission to do that!'
  player-only: '&cThis command can only be used by players!'
  invalid-command: '&cInvalid command usage!'
  database-error: '&cA database error occurred. Please contact an administrator.'
  config-error: '&cConfiguration error. Please check the console.'
  cooldown: '&cPlease wait &e{time} &cbefore using this again!'
  
help:
  header: '&8&m----------&r &6AFK Room Help &8&m----------'
  afkshop: '&e/afkshop &8- &7Open the AFK shop'
  afkrank: '&e/afkrank &8- &7View your AFK rank'
  afkquest: '&e/afkquest &8- &7View daily quests'
  afkboost: '&e/afkboost &8- &7Manage boosters'
  afkdaily: '&e/afkdaily &8- &7Claim daily rewards'
  afktop: '&e/afktop &8- &7View leaderboard'
  afkconfig: '&e/afkconfig &8- &7Manage configuration (Admin)'
  afk-admin: '&e/afk <reload|coins|set|stats> &8- &7Admin commands'
  footer: '&8&m--------------------------------'

time:
  seconds: '{time}s'
  minutes: '{time}m'
  hours: '{time}h'
  days: '{time}d'
  format: '{days}d {hours}h {minutes}m'
  
numbers:
  thousand: '{number}K'
  million: '{number}M'
  billion: '{number}B'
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
