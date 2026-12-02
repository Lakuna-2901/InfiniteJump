# ReflexAPI compile-time stub

The Reflex anti-cheat is defunct and its Maven repository
(archiva.reflex.rip) is gone, so the original `rip.reflex:ReflexAPI:7`
artifact can no longer be resolved. InfiniteJump only uses a tiny part
of that API (the `Cheat` enum's `Speed` constant and `ReflexCheckEvent`),
so this directory contains a minimal stub of just that surface.

The stub is **not** packaged into the plugin jar (the pom references it
with system scope, like the bundled Matrix/Spartan API jars). If a real
Reflex plugin were installed at runtime, its own classes would be used.

To build the stub jar before `mvn package`:

```sh
PAPER_JAR=$(find ~/.m2 -name 'paper-api-1.21.1-R0.1-SNAPSHOT.jar' | head -1)
javac -cp "$PAPER_JAR" -d /tmp/reflex-stub-classes $(find libs/reflex-stub -name '*.java')
jar --create --file libs/ReflexAPI-stub.jar -C /tmp/reflex-stub-classes .
```
