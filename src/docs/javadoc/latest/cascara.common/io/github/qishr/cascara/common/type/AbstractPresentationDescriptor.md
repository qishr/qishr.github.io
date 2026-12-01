Package [io.github.qishr.cascara.common.type](index.md)

# Class AbstractPresentationDescriptor
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        [io.github.qishr.cascara.common.type.AbstractTypeDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)<T><br/>
                io.github.qishr.cascara.common.type.AbstractPresentationDescriptor<br/>
<br/>
All Implemented Interfaces:<br/>
    [PresentationDescriptor](../../../../../../io/github/qishr/cascara/common/type/PresentationDescriptor.md)<T, P>

Direct Known Subtypes:<br/>
    [ColorPrimitiveDescriptor](../../../../../../io/github/qishr/cascara/common/type/cascara/ColorPrimitiveDescriptor.md)


----

<span style="font-family: monospace; font-size: 80%;">public abstract class __AbstractPresentationDescriptor__<br/>extends [AbstractTypeDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)<T>
</span>


## Field Summary

| Modifier and Type                                                                                                | Field                                                 | Description |
|------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------|-------------|
| public static final [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [KEYWORD_CONTENT_ENCODING](#keyword_content_encoding) |             |
| public static final [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [KEYWORD_FORMAT](#keyword_format)                     |             |



## Constructor Summary

| Constructor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Description |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| AbstractPresentationDescriptor([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> jvmType, [PrimitiveType](../../../../../../io/github/qishr/cascara/common/type/PrimitiveType.md) schemaType, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) format, [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<P> presentationClass)                                                                                                               |             |
| AbstractPresentationDescriptor([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<T> jvmType, [PrimitiveType](../../../../../../io/github/qishr/cascara/common/type/PrimitiveType.md) schemaType, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) format, [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<P> presentationClass, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) contentEncoding) |             |



## Method Summary

| Modifier and Type                                                                                   | Method                                                                                                                                                                                                                               | Description |
|-----------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [getFormat](#getformat)()                                                                                                                                                                                                            |             |
| public [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)   | [getPresentationClass](#getpresentationclass)()                                                                                                                                                                                      |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [getContentEncoding](#getcontentencoding)()                                                                                                                                                                                          |             |
| public void                                                                                         | [populateSchema](#populateschema)([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> schema)                                                                                             |             |
| public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) | [toPrimitive](#toprimitive)(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)                                                                                 |             |
| protected void                                                                                      | [formatError](#formaterror)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector) |             |


### Methods inherited from [AbstractTypeDescriptor](../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)

getSchemaType, getServiceProperties, getJvmType


## Field Details

### KEYWORD_CONTENT_ENCODING

<span style="font-family: monospace; font-size: 80%;">public static final [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __KEYWORD_CONTENT_ENCODING__</span>



**See Also:**


[Constant Field Values](../../../../../../constant-values.md)



---

### KEYWORD_FORMAT

<span style="font-family: monospace; font-size: 80%;">public static final [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __KEYWORD_FORMAT__</span>



**See Also:**


[Constant Field Values](../../../../../../constant-values.md)



---


## Method Details

### getFormat

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getFormat__()</span>




---

### getPresentationClass

<span style="font-family: monospace; font-size: 80%;">public [Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html) __getPresentationClass__()</span>



**Specified By:**

[PresentationDescriptor](../../../../../../io/github/qishr/cascara/common/type/PresentationDescriptor.md)


---

### getContentEncoding

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getContentEncoding__()</span>




---

### populateSchema

<span style="font-family: monospace; font-size: 80%;">public void __populateSchema__([MapAstNode](../../../../../../io/github/qishr/cascara/common/lang/ast/MapAstNode.md)<?, ?, ?> schema)</span>



**Specified By:**

[PresentationDescriptor](../../../../../../io/github/qishr/cascara/common/type/PresentationDescriptor.md)

**Overrides:**

[AbstractTypeDescriptor](../../../../../../../cascara.common/io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md#populateschema)


---

### toPrimitive

<span style="font-family: monospace; font-size: 80%;">public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) __toPrimitive__(T jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>




---

### formatError

<span style="font-family: monospace; font-size: 80%;">protected void __formatError__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector)</span>




---

