# Changelog

## 0.2.1+26.3
- Added full **Minecraft 26.4** support alongside **Minecraft 26.3** (replaced removed `Mth.clamp` calls with Java 25 `Math.clamp` for universal 26.3/26.4 binary compatibility on Fabric and NeoForge).

## 0.2.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3** (Java 25, unobfuscated).
- Added **NeoForge 26.3** support alongside **Fabric 26.3** via modern MultiLoader Gradle (`fabric-loom` + `ModDevGradle`).
- Migrated from legacy Yarn mappings to native unobfuscated Mojang mappings (`TracingExecutor`, `Blaze3D.openPath`, `minecraft.gui.setScreen`).
- Preserved Tracy profiler thread naming (`TracyClient.setThreadName`) and made config initialization thread-safe across all executor paths (`backgroundExecutor`, `ioPool`, `IntegratedServer`).
- Updated `IntegratedServerMixin` to capture `serverThread` via MixinExtras `@Local`, improving resilience across future 26.x drops.
