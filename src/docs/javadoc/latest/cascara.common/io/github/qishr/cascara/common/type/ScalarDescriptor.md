Package [io.github.qishr.cascara.common.type](index.md)

# Interface ScalarDescriptor
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.type.ScalarDescriptor<br/>
<br/>
All Implemented Interfaces:<br/>
    [TypeDescriptor](../../../../../../io/github/qishr/cascara/common/type/TypeDescriptor.md)<T>

All Known Implementing Classes:<br/>
    [PresentationDescriptor](../../../../../../io/github/qishr/cascara/common/type/PresentationDescriptor.md), [AbstractScalarDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractScalarDescriptor.md), [AbstractFormatDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractFormatDescriptor.md)


----

<span style="font-family: monospace; font-size: 80%;">public interface __ScalarDescriptor__</span>


## Method Summary

| Modifier and Type                                                                                            | Method                                                                                                                                                                                                                               | Description                                                                               |
|--------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------|
| public abstract T                                                                                            | [toJvmType](#tojvmtype)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType) | Converts the `text` into the JVM type specified by this TypeDescriptor.                   |
| public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) | [toPrimitive](#toprimitive)(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)                                                                                 | Converts the JVM type specified by this TypeDescriptor into a JSON Schema primitive type. |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [getFormat](#getformat)()                                                                                                                                                                                                            | Retuns the JSON Schema `format` used by this TypeDescriptor.                              |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [getContentEncoding](#getcontentencoding)()                                                                                                                                                                                          | Returns the JSON Schema `contentEncoding` use by this TypeDescriptor.                     |
| public default void                                                                                          | [populateSchema](#populateschema)([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> node)                                                                                               |                                                                                           |



## Method Details

### toJvmType

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract T __toJvmType__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>

Converts the `text` into the JVM type specified by this TypeDescriptor.


---

### toPrimitive

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) __toPrimitive__(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>

Converts the JVM type specified by this TypeDescriptor into a JSON Schema primitive type.

**Returns:**

One of: null, string, integer (JVM Long), number (JVM Double), boolean.


---

### getFormat

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getFormat__()</span>

Retuns the JSON Schema `format` used by this TypeDescriptor.


---

### getContentEncoding

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getContentEncoding__()</span>

Returns the JSON Schema `contentEncoding` use by this TypeDescriptor.


---

### populateSchema

<span style="font-family: monospace; font-size: 80%;">public default void __populateSchema__([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> node)</span>



**Specified By:**

[TypeDescriptor](../../../../../../io/github/qishr/cascara/common/type/TypeDescriptor.md)


---

