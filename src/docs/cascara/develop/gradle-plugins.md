# Gradle Plugins

The following Gradle plugins are required for building any Cascara module:

```groovy
plugins {
    id "io.github.qishr.cascara.conventions" version "0.2.0"
    id "io.github.qishr.cascara.publish" version "0.1.1"
}
```

### Shared Conventions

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

### Publishing Conventions

`io.github.qishr.cascara.publish`

Shared conventions for locally publishing Cascara modules.

- Publishing to Maven Local
- Signing artifacts
- Configuring POM
