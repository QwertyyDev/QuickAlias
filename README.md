# QuickAlias

A modern, lightweight alias system for Minecraft servers built for performance, simplicity and full control.

## What is QuickAlias?

QuickAlias is a powerful yet minimalistic plugin that allows you to create and manage command aliases with ease. It lets you turn long or complex commands into short, memorable ones while fully supporting arguments, tab completion, and special characters. It is designed for server owners who want clean systems without unnecessary complexity.

## Core Features

### Fast & Lightweight
QuickAlias is optimized for performance and does not introduce unnecessary load or lag to your server.

### Flexible Alias System
You can execute any command using multiple aliases effortlessly, making command usage faster and more intuitive.

### Turkish Character Support
The plugin fully supports Turkish characters such as ç, ş, ğ, ü, ö, ı, allowing localization without issues.

### Argument Compatibility
Aliases work perfectly with commands that include arguments.

```
/feed player
/heal player
```

### Smart Tab Completion
QuickAlias provides smooth tab completion including alias suggestions and argument suggestions for a better user experience.

### Easy In-Game Management
You can manage aliases directly in-game without editing configuration files.

## Commands

### Create Alias
```
/alias add <alias> <command>
```

### Remove Alias
```
/alias remove <alias>
```

### List Aliases
```
/alias list
```

## Example Usage

```
/alias add ev home
/alias add merkez spawn
/alias add iyileştir heal
```

You can then use:

```
/ev
/merkez
/iyileştir player
```

## Configuration

QuickAlias is designed to be simple and efficient. There is no complex setup required. Aliases are stored and loaded automatically using a clean and optimized system.

## How It Works

When a player uses an alias, the plugin detects the alias, matches it to the original command, transfers all arguments correctly, and executes it instantly. This entire process happens in milliseconds.

## Technical Details

QuickAlias is compatible with Spigot and Paper servers. It is optimized for performance, built with a clean code structure, and contains no unnecessary files or directories.

## Developer

Qwertydev
