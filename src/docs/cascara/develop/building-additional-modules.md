# Building Additional Modules from Source

## Prequisites

- Gradle 9.0 or later is required.
- JDK 21+ or later is required.
- For **cascara-ui**, JDK 25 and JavaFX are required.
- [Cascara core modules](building-core-modules.md)

## Obtaining the Source Code

```bash
--8<-- "scripts/cascara-extras-download.sh"
```

## Compiling

This script builds the modules in the correct order:

```bash
--8<-- "scripts/cascara-extras-build.sh"
```


## Build Order

2. **cascara-format-vsix** (depends on *core modules*)
3. **cascara-lang-ct** (depends on *core modules*, plus `cascara-format-vsix`)
4. **cascara-ui** (depends on *core modules*, plus `cascara-format-vsix`)
4. **cascara-logging-log4j** (depends on `cascara-common`)
