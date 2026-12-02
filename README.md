# InfiniteJump
[![Java CI](https://github.com/MrMicky-FR/InfiniteJump/actions/workflows/build.yml/badge.svg)](https://github.com/MrMicky-FR/InfiniteJump/actions/workflows/build.yml)

The ultimate Bukkit double jump plugin: double jump, triple jump, infinite jump and more !

## Downloads
You can download releases and find more information on [SpigotMC](https://www.spigotmc.org/resources/inifinitejump.51522/).

## Paper 1.21.1 port (Lakuna-2901 fork)

This fork ports InfiniteJump to Paper 1.21.1 (Java 21). Notes:

- Based on the upstream GitHub sources at version 1.3.0. The newer 1.3.1
  release on SpigotMC is binary-only, so its changes are not included
  (and could not be reviewed).
- The Reflex anti-cheat hook is compiled against a minimal stub, because
  the original ReflexAPI Maven repository no longer exists. See
  `libs/reflex-stub/README.md` for how to build `libs/ReflexAPI-stub.jar`
  before running `mvn package` (CI does this automatically).
- The update checker is disabled by default in `config.yml`: upstream is
  unmaintained, so the check could never match and only warned on startup.
- If the server also runs HuskSync, note that HuskSync overwrites player
  abilities with its synced data on join, which can briefly suppress the
  double jump until the player lands or re-toggles flight.
