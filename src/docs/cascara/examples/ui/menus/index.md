---
tags:
  - UI
---

# Menus

Adding menus to a desktop app with Cascara is simple.

First, get the `CascaraMenus` object for your stage:

```java
CascaraMenus menus = CascaraMenus.get(stage);
```

Then

```java
CascaraMenus menus = CascaraMenus.get(stage);
```


In context:

```java
--8<-- "examples/uimenus/MenusDemo.java"
```

## MacOS Menu Bar

Cascara supports the MacOS menu bar at the top of the screen.

To add this functionality to your app, add the following dependency:

```groovy
implementation "io.github.qishr:cascara-macos-menus:0.3.0"
```

No code changes are needed, and it doesn't interfere with running the app on Linux or Windows.