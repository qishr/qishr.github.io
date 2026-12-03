Package [io.github.qishr.cascara.macos.files](index.md)

# Interface ObjCRuntime
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.macos.files.MacosMovedFileListener.ObjCRuntime<br/>
<br/>
All Implemented Interfaces:<br/>
    Library

Enclosing Class:<br/>
    [io.github.qishr.cascara.macos.files.MacosMovedFileListener](../../../../../../io/github/qishr/cascara/macos/files/MacosMovedFileListener.md)


----

<span style="font-family: monospace; font-size: 80%;">public static interface __ObjCRuntime__</span>


## Field Summary

| Modifier and Type               | Field                 | Description |
|---------------------------------|-----------------------|-------------|
| public static final ObjCRuntime | [INSTANCE](#instance) |             |



## Method Summary

| Modifier and Type       | Method                                                                                                                                                                                   | Description |
|-------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public abstract Pointer | [objc_allocateClassPair](#objc_allocateclasspair)(Pointer superclass, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, int extraBytes) |             |
| public abstract void    | [objc_registerClassPair](#objc_registerclasspair)(Pointer cls)                                                                                                                           |             |
| public abstract boolean | [class_addMethod](#class_addmethod)(Pointer cls, Pointer name, Callback imp, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) types)         |             |
| public abstract boolean | [class_addProtocol](#class_addprotocol)(Pointer cls, Pointer protocol)                                                                                                                   |             |
| public abstract Pointer | [objc_getProtocol](#objc_getprotocol)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                 |             |



## Field Details

### INSTANCE

<span style="font-family: monospace; font-size: 80%;">public static final ObjCRuntime __INSTANCE__</span>




---


## Method Details

### objc_allocateClassPair

<span style="font-family: monospace; font-size: 80%;">public abstract Pointer __objc_allocateClassPair__(Pointer superclass, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, int extraBytes)</span>




---

### objc_registerClassPair

<span style="font-family: monospace; font-size: 80%;">public abstract void __objc_registerClassPair__(Pointer cls)</span>




---

### class_addMethod

<span style="font-family: monospace; font-size: 80%;">public abstract boolean __class_addMethod__(Pointer cls, Pointer name, Callback imp, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) types)</span>




---

### class_addProtocol

<span style="font-family: monospace; font-size: 80%;">public abstract boolean __class_addProtocol__(Pointer cls, Pointer protocol)</span>




---

### objc_getProtocol

<span style="font-family: monospace; font-size: 80%;">public abstract Pointer __objc_getProtocol__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

