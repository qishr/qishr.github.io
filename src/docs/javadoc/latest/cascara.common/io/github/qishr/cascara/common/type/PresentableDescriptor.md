Package [io.github.qishr.cascara.common.type](index.md)

# Interface PresentationDescriptor
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.type.PresentationDescriptor<br/>
<br/>
All Implemented Interfaces:<br/>
    [ScalarDescriptor](../../../../../../io/github/qishr/cascara/common/type/ScalarDescriptor.md)<T>

All Known Implementing Classes:<br/>
    [AbstractPresentationDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractPresentationDescriptor.md)


----

<span style="font-family: monospace; font-size: 80%;">public interface __PresentationDescriptor__</span>


## Method Summary

| Modifier and Type                                                                                            | Method                                                                                                                                                               | Description                                                                               |
|--------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|
| public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) | [toPrimitive](#toprimitive)(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType, P presentation) | Converts the JVM type specified by this TypeDescriptor into a JSON Schema primitive type. |
| public abstract [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)   | [getPresentationClass](#getpresentationclass)()                                                                                                                      |                                                                                           |
| public default void                                                                                          | [populateSchema](#populateschema)([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> node)                               |                                                                                           |



## Method Details

### toPrimitive

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) __toPrimitive__(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType, P presentation)</span>

Converts the JVM type specified by this TypeDescriptor into a JSON Schema primitive type.

**Returns:**

One of: null, string, integer (JVM Long), number (JVM Double), boolean.


---

### getPresentationClass

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html) __getPresentationClass__()</span>




---

### populateSchema

<span style="font-family: monospace; font-size: 80%;">public default void __populateSchema__([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> node)</span>



**Specified By:**

[ScalarDescriptor](../../../../../../io/github/qishr/cascara/common/type/ScalarDescriptor.md)


---

