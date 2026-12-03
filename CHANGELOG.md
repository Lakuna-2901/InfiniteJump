# Changelog

Changes introduced by this revival port. The original project's own history lives in the original repository ([MrMicky-FR/InfiniteJump](https://github.com/MrMicky-FR/InfiniteJump)) and in this fork's git history.

## [1.3.0-lakuna.2] — 2026-12-03

Unofficial port of [MrMicky-FR/InfiniteJump](https://github.com/MrMicky-FR/InfiniteJump) to Paper 1.21.1 / Java 21. License: MIT (unchanged from the original).

### Port changes
- Paper API 1.21.1; Java 21; api-version 1.21.
- Particle name CRIT_MAGIC -> ENCHANTED_HIT (config default and fallback fixed).
- FastReflection no longer fails on unversioned CraftBukkit packages.
- ReflexAPI (whose upstream repository is gone) is replaced by a minimal in-tree compile-time stub; the stub jar is not bundled.
- 1.3.0-lakuna.2: the update checker now defaults to off.

### Verification
- Built successfully and verified running on a Paper 1.21.1 test server (survival2).
