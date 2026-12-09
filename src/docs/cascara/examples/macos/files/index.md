---
tags:
  - Mac
---

# MacOS Files

MacOS handles opening files with desktop apps differently from Linux and Windows.

On Linux and Windows to open a file with an app the file's path is passed into the app via the arguments to the app's `main` method. If you open a second file with the app this way, another instance of the app is used for the second file.

On macOS, the operating system sends an event to the app. If the app is already open, the open app is notified of the file open event, meaning that there is only once instance of the app.

Furthermore, if the file's name or location changes while it's open in the app, macOS notifies the app of its new name or location.

Cascara's `cascara-macos-files` module handles these events seamlessly via its `File` and `MacosMovedFileListener`.

To add this functionality to your app, add the following dependency:

```groovy
implementation "io.github.qishr:cascara-macos-files:2.0.0"
```

To handle file opening events, place a static block at the top of the class that extends `Application`, telling `MacosOpenFileListener`

```java
public class MacosFilesDemo extends Application {
    static {
        MacosOpenFileListener.setHandler(uri -> {
            MacosFilesDemo.onOpenUri(uri);
        });
    }
}
```

To handle file move events for a path:

```java
MacosMovedFileListener listener = new MacosMovedFileListener();
listener.setHandler(newPath ->
    Platform.runLater(() -> openFile(newPath.toUri()))
);
listener.watch(path);
```

If you open multiple files, use multiple `MacosMovedFileListener`s.

If you close the file, stop recieving events for it by calling:

```java
listener.close();
```


## MacosFilesDemo


```java
--8<-- "examples/macosfiles/MacosFilesDemo.java"
```
