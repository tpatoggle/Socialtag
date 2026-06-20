# SocialTag — Fabric Mod for Minecraft 1.21.1

Display an interactive social media card on your inventory screen.

## Features

- **Platforms**: TikTok, YouTube, Twitch, Discord, X/Twitter
- **Interactive Card**: Click to copy username, hover animation
- **Verified Badge**: Mark your account as verified
- **Custom Color**: Set your card's background color
- **Drag & Drop**: Hold ALT and drag to reposition
- **Hide While Streaming**: Auto-hide when OBS/Streamlabs is running
- **Configurable**: Full GUI via Mod Menu
- **Persistent**: Settings saved to `config/socialtag.json`

## Installation

1. Install Fabric Loader 0.16.5+
2. Install Fabric API 0.102.0+1.21.1
3. Drop `socialtag-1.0.0.jar` into `.minecraft/mods/`
4. Launch Minecraft

## Configuration

Open your inventory (E), then:
- **Drag**: Hold ALT and drag the card to reposition
- **Config**: Open Mod Menu → SocialTag → Config

## Building

```bash
python3 create_mod_icon.py
python3 generate_icons.py
./gradlew build
```

JAR output: `build/libs/socialtag-1.0.0.jar`

## License

MIT
