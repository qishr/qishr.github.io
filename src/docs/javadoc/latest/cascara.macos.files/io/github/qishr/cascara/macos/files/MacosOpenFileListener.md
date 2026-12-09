Package [io.github.qishr.cascara.macos.files](index.md)

# Class MacosOpenFileListener
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.macos.files.MacosOpenFileListener<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __MacosOpenFileListener__</span>

Listens for macOS Carbon framework Apple Events and calls a handler method set up via setHandler.


## Nested Class Summary

| Modifier and Type | Class                                                                                               | Description |
|-------------------|-----------------------------------------------------------------------------------------------------|-------------|
| public static     | [io.github.qishr.cascara.macos.files.MacosOpenFileListener.AEDesc](MacosOpenFileListener.AEDesc.md) |             |



## Field Summary

| Modifier and Type            | Field                           | Description |
|------------------------------|---------------------------------|-------------|
| public static final Callback | [GURL_CALLBACK](#gurl_callback) |             |
| public static final Callback | [ODOC_CALLBACK](#odoc_callback) |             |



## Constructor Summary

| Constructor             | Description |
|-------------------------|-------------|
| MacosOpenFileListener() |             |



## Method Summary

| Modifier and Type  | Method                                                                                                                                               | Description                             |
|--------------------|------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------|
| public static void | [setHandler](#sethandler)([OpenFileHandler](../../../../../../io/github/qishr/cascara/macos/files/MacosOpenFileListener.OpenFileHandler.md) handler) | Configures a handler method for events. |



## Field Details

### GURL_CALLBACK

<span style="font-family: monospace; font-size: 80%;">public static final Callback __GURL_CALLBACK__</span>




---

### ODOC_CALLBACK

<span style="font-family: monospace; font-size: 80%;">public static final Callback __ODOC_CALLBACK__</span>




---


## Method Details

### setHandler

<span style="font-family: monospace; font-size: 80%;">public static void __setHandler__([OpenFileHandler](../../../../../../io/github/qishr/cascara/macos/files/MacosOpenFileListener.OpenFileHandler.md) handler)</span>

Configures a handler method for events.


---

