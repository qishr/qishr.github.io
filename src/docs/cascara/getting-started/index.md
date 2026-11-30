# Getting Started with Cascara

*Cascara* is available in the [Maven Central](https://mvnrepository.com/artifact/io.github.qishr) repository.

The source code is hosted on [GitHub](https://github.com/qishr/). See [building from source](../develop/building-from-source/core-modules.md) for more information.

*Cascara* is open source, and is licensed under the GPL v3 license, with a *Special Runtime Exception* allowing the binary JARs published on Maven Central to be linked and distributed with commercial applications.

## Cascara Core

*Cascara Core* is the set of *Cascara* modules on which everything else is built.

To use *Cascara Core* in a your project, add the following dependencies:

=== "Gradle"
    ```groovy
    --8<-- "build-schema.gradle"
    ```
=== "Maven"
    ```xml
    --8<-- "pom-schema.xml"
    ```

## Cascara UI

*Cascara UI* can be used in projects that use JavaFX.

To use *Cascara UI* in a your project, add the following dependencies:

=== "Gradle"
    ```groovy
    --8<-- "build-ui.gradle"
    ```
=== "Maven"
    ```xml
    --8<-- "pom-ui.xml"
    ```