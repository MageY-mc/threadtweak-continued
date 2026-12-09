# Changelog

## 0.2.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3** (Java 25, unobfuscated).
- Added **NeoForge 26.3** support alongside **Fabric 26.3** via modern MultiLoader Gradle (`fabric-loom` + `ModDevGradle`).
- Migrated from legacy Yarn mappings to native unobfuscated Mojang mappings (`TracingExecutor`, `Blaze3D.openPath`, `minecraft.gui.setScreen`).
- Preserved Tracy profiler thread naming (`TracyClient.setThreadName`) and made config initialization thread-safe across all executor paths (`backgroundExecutor`, `ioPool`, `IntegratedServer`).
- Updated `IntegratedServerMixin` to capture `serverThread` via MixinExtras `@Local`, improving resilience across future 26.x drops.
