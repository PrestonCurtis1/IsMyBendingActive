# IsMyBendingActive

Displays a bossbar showing whether your bending is currently active or inactive with configurable updates and PlaceholderAPI support.

## Features

- **Bossbar Display**: Shows a visual bossbar indicating your bending status (Active/Inactive)
- **Color Coding**: Green bossbar for active bending, red for inactive
- **Toggleable**: Use `/bendbar` command to toggle the bossbar on/off
- **Configurable**: Customize update interval and bossbar prefix
- **PlaceholderAPI**: Use `%bending_active%` placeholder in other plugins
- **ProjectKorra Integration**: Works seamlessly with ProjectKorra bending plugin

## Installation

1. Place the plugin jar in your server's `plugins` folder
2. Restart your server
3. Configure settings in ProjectKorra's config if needed

## Configuration

Edit ProjectKorra's config to customize:

```yaml
unprankable.ismybendingactive.updateIntervalTicks: 100    # How often the bossbar updates (in ticks, 1 tick = 0.05 seconds)
unprankable.ismybendingactive.bossBarPrefix: "Bending: "  # Text prefix for the bossbar
```

## Commands

- `/bendbar` - Toggle your bending status bossbar on/off

## Permissions

- `ismybendingactive.toggle` - Allows players to use the `/bendbar` command (default: true)

## Placeholders

- `%bending_active%` - Shows "Active" or "Inactive" based on your bending status (requires PlaceholderAPI)

## Dependencies

- **ProjectKorra** - Required for bending system integration
- **PlaceholderAPI** - Optional, for placeholder support

## Authors

- Unprankable

