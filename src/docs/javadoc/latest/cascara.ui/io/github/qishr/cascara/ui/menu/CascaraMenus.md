Package [io.github.qishr.cascara.ui.menu](index.md)

# Interface CascaraMenus
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.ui.menu.CascaraMenus<br/>
<br/>
All Implemented Interfaces:<br/>
    [ServiceProvider](../../../../../../../cascara.common/io/github/qishr/cascara/common/service/ServiceProvider.md)

All Known Implementing Classes:<br/>
    [CascaraMacosMenus](../../../../../../../cascara.macos.menus/io/github/qishr/cascara/macos/menus/CascaraMacosMenus.md), [StandardCascaraMenus](../../../../../../io/github/qishr/cascara/ui/menu/StandardCascaraMenus.md)


----

<span style="font-family: monospace; font-size: 80%;">public interface __CascaraMenus__</span>


## Method Summary

| Modifier and Type                                                                                             | Method                                                                                                                                                                                                                | Description |
|---------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public abstract void                                                                                          | [setOnAbout](#setonabout)([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)                                                                                   |             |
| public abstract void                                                                                          | [setOnSettings](#setonsettings)([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)                                                                             |             |
| public abstract void                                                                                          | [setOnQuit](#setonquit)([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)                                                                                     |             |
| public abstract [ObservableMenuItem](../../../../../../io/github/qishr/cascara/ui/menu/ObservableMenuItem.md) | [getRoot](#getroot)()                                                                                                                                                                                                 |             |
| public abstract [ObservableMenuItem](../../../../../../io/github/qishr/cascara/ui/menu/ObservableMenuItem.md) | [addWindowMenu](#addwindowmenu)()                                                                                                                                                                                     |             |
| public abstract void                                                                                          | [initialize](#initialize)([Stage](https://openjfx.io/javadoc/25/javafx.graphics/javafx/stage/Stage.html) stage, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) appName) |             |
| public static [CascaraMenus](../../../../../../io/github/qishr/cascara/ui/menu/CascaraMenus.md)               | [get](#get)([Stage](https://openjfx.io/javadoc/25/javafx.graphics/javafx/stage/Stage.html) stage, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) appName)               |             |



## Method Details

### setOnAbout

<span style="font-family: monospace; font-size: 80%;">public abstract void __setOnAbout__([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)</span>




---

### setOnSettings

<span style="font-family: monospace; font-size: 80%;">public abstract void __setOnSettings__([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)</span>




---

### setOnQuit

<span style="font-family: monospace; font-size: 80%;">public abstract void __setOnQuit__([Runnable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Runnable.html) handler)</span>




---

### getRoot

<span style="font-family: monospace; font-size: 80%;">public abstract [ObservableMenuItem](../../../../../../io/github/qishr/cascara/ui/menu/ObservableMenuItem.md) __getRoot__()</span>




---

### addWindowMenu

<span style="font-family: monospace; font-size: 80%;">public abstract [ObservableMenuItem](../../../../../../io/github/qishr/cascara/ui/menu/ObservableMenuItem.md) __addWindowMenu__()</span>




---

### initialize

<span style="font-family: monospace; font-size: 80%;">public abstract void __initialize__([Stage](https://openjfx.io/javadoc/25/javafx.graphics/javafx/stage/Stage.html) stage, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) appName)</span>




---

### get

<span style="font-family: monospace; font-size: 80%;">public static [CascaraMenus](../../../../../../io/github/qishr/cascara/ui/menu/CascaraMenus.md) __get__([Stage](https://openjfx.io/javadoc/25/javafx.graphics/javafx/stage/Stage.html) stage, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) appName)</span>




---

