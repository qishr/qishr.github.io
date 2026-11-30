# Building Core Modules from Source

## Prequisites

- Gradle 9.0 or later is required.
- JDK 21+ or later is required.


## Obtaining the Source Code

```bash
--8<-- "scripts/cascara-core-download.sh"
```

## Compiling

This script builds the modules in the correct order:

```bash
--8<-- "scripts/cascara-core-build.sh"
```

## Dependencies

### Gradle Plugins

These Gradle plugins are required by every Cascara module.

#### Shared Conventions

`io.github.qishr.cascara.conventions`

Shared conventions for both library and app building.

- Configures JDK version
- Compiler arguments
- Assigning archive name
- JAR manifest configuration
- JAR signing
- Populating `build/modulepath`
- Test logging
- Jacoco coverage reporting

#### Publishing Conventions

`io.github.qishr.cascara.publish`

Shared conventions for locally publishing Cascara modules.

- Publishing to Maven Local
- Signing artifacts
- Configuring POM


### Build Order

!!! note
    The `integration-test` subprojects of various modules depend on `cascara-common` and the `cascara-test-common-junit` artifact from the `cascara-common` repository being published to Maven Local.

1. **cascara-common-annotation**
2. **cascara-common** (depends on `cascara-common-annotation`)
3. **cascara-test-common-junit** (depends on `cascara-common`)
5. **cascara-lang-json** (depends on `cascara-common`)
6. **cascara-lang-xml** (depends on `cascara-common`)
7. **cascara-lang-yaml** (depends on `cascara-common`)
8. **cascara-common-io** (depends on `cascara-common`, `cascara-lang-yaml`)
9. **cascara-schema** (depends on `cascara-common`, `cascara-common-io`, `cascara-lang-json`)

