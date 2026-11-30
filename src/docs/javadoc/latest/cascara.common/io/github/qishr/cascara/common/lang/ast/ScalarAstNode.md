Package [io.github.qishr.cascara.common.lang.ast](index.md)

# Interface ScalarAstNode
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.lang.ast.ScalarAstNode<br/>
<br/>
All Implemented Interfaces:<br/>
    [AstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/AstNode.md)

All Known Implementing Classes:<br/>
    [GenericAstScalar](../../../../../../../io/github/qishr/cascara/common/lang/generic/GenericAstScalar.md), [JsonComment](../../../../../../../../cascara.lang.json/io/github/qishr/cascara/lang/json/ast/JsonComment.md), [JsonScalar](../../../../../../../../cascara.lang.json/io/github/qishr/cascara/lang/json/ast/JsonScalar.md), [YamlScalar](../../../../../../../../cascara.lang.yaml/io/github/qishr/cascara/lang/yaml/ast/YamlScalar.md)


----

<span style="font-family: monospace; font-size: 80%;">public interface __ScalarAstNode__</span>


## Method Summary

| Modifier and Type                                                                                              | Method                                                                                                                               | Description                                                                                                                                                      |
|----------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| public abstract [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md)      | [getQuoteStyle](#getquotestyle)()                                                                                                    | Returns the [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) used by a node: PLAIN, SINGLE, DOUBLE, LITERAL, or FOLDED. |
| public abstract [ScalarAstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/ScalarAstNode.md) | [setQuoteStyle](#setquotestyle)([QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) style)     | Sets the [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) used by a node                                                |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)   | [getLexeme](#getlexeme)()                                                                                                            | Returns the exact, unparsed text block directly from the file buffer.                                                                                            |
| public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)   | [getPrimitive](#getprimitive)()                                                                                                      | Returns the Java-native representation of the scalar (e.g., Integer, Boolean, String).                                                                           |
| public abstract [ScalarAstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/ScalarAstNode.md) | [setPrimitive](#setprimitive)([Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) jvmValue) |                                                                                                                                                                  |
| public abstract [PrimitiveType](../../../../../../../io/github/qishr/cascara/common/type/PrimitiveType.md)     | [getPrimitiveType](#getprimitivetype)()                                                                                              |                                                                                                                                                                  |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)   | [getContent](#getcontent)()                                                                                                          |                                                                                                                                                                  |
| public default [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)    | [asString](#asstring)()                                                                                                              | Returns the string form or the primitive.                                                                                                                        |
| public default [Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)    | [asNumber](#asnumber)()                                                                                                              |                                                                                                                                                                  |
| public default [Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)    | [asNumber](#asnumber)([Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html) defaultValue)     |                                                                                                                                                                  |
| public default long                                                                                            | [asInteger](#asinteger)()                                                                                                            |                                                                                                                                                                  |
| public default long                                                                                            | [asInteger](#asinteger)(long defaultValue)                                                                                           |                                                                                                                                                                  |
| public default int                                                                                             | [asInt](#asint)()                                                                                                                    |                                                                                                                                                                  |
| public default int                                                                                             | [asInt](#asint)(int defaultValue)                                                                                                    |                                                                                                                                                                  |
| public default long                                                                                            | [asLong](#aslong)()                                                                                                                  |                                                                                                                                                                  |
| public default long                                                                                            | [asLong](#aslong)(long defaultValue)                                                                                                 |                                                                                                                                                                  |
| public default double                                                                                          | [asDouble](#asdouble)()                                                                                                              |                                                                                                                                                                  |
| public default double                                                                                          | [asDouble](#asdouble)(double defaultValue)                                                                                           |                                                                                                                                                                  |
| public default boolean                                                                                         | [asBoolean](#asboolean)()                                                                                                            | Returns the boolean value of the scalar, if there is one, otherwise results false.                                                                               |
| public default boolean                                                                                         | [asBoolean](#asboolean)(boolean defaultValue)                                                                                        | Returns the boolean value of the scalar, if there is one, otherwise the specified default is returned.                                                           |



## Method Details

### getQuoteStyle

<span style="font-family: monospace; font-size: 80%;">public abstract [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) __getQuoteStyle__()</span>

Returns the [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) used by a node: PLAIN, SINGLE, DOUBLE, LITERAL, or FOLDED.


---

### setQuoteStyle

<span style="font-family: monospace; font-size: 80%;">public abstract [ScalarAstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/ScalarAstNode.md) __setQuoteStyle__([QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) style)</span>

Sets the [QuoteStyle](../../../../../../../io/github/qishr/cascara/common/lang/util/QuoteStyle.md) used by a node


---

### getLexeme

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getLexeme__()</span>

Returns the exact, unparsed text block directly from the file buffer.


---

### getPrimitive

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) __getPrimitive__()</span>

Returns the Java-native representation of the scalar (e.g., Integer, Boolean, String).


---

### setPrimitive

<span style="font-family: monospace; font-size: 80%;">public abstract [ScalarAstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/ScalarAstNode.md) __setPrimitive__([Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) jvmValue)</span>




---

### getPrimitiveType

<span style="font-family: monospace; font-size: 80%;">public abstract [PrimitiveType](../../../../../../../io/github/qishr/cascara/common/type/PrimitiveType.md) __getPrimitiveType__()</span>




---

### getContent

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getContent__()</span>




---

### asString

<span style="font-family: monospace; font-size: 80%;">public default [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __asString__()</span>

Returns the string form or the primitive.If the primitive is `null`, an empty string is returned.

**Specified By:**

[AstNode](../../../../../../../io/github/qishr/cascara/common/lang/ast/AstNode.md)


---

### asNumber

<span style="font-family: monospace; font-size: 80%;">public default [Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html) __asNumber__()</span>




---

### asNumber

<span style="font-family: monospace; font-size: 80%;">public default [Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html) __asNumber__([Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html) defaultValue)</span>




---

### asInteger

<span style="font-family: monospace; font-size: 80%;">public default long __asInteger__()</span>




---

### asInteger

<span style="font-family: monospace; font-size: 80%;">public default long __asInteger__(long defaultValue)</span>




---

### asInt

<span style="font-family: monospace; font-size: 80%;">public default int __asInt__()</span>




---

### asInt

<span style="font-family: monospace; font-size: 80%;">public default int __asInt__(int defaultValue)</span>




---

### asLong

<span style="font-family: monospace; font-size: 80%;">public default long __asLong__()</span>




---

### asLong

<span style="font-family: monospace; font-size: 80%;">public default long __asLong__(long defaultValue)</span>




---

### asDouble

<span style="font-family: monospace; font-size: 80%;">public default double __asDouble__()</span>




---

### asDouble

<span style="font-family: monospace; font-size: 80%;">public default double __asDouble__(double defaultValue)</span>




---

### asBoolean

<span style="font-family: monospace; font-size: 80%;">public default boolean __asBoolean__()</span>

Returns the boolean value of the scalar, if there is one, otherwise results false.


---

### asBoolean

<span style="font-family: monospace; font-size: 80%;">public default boolean __asBoolean__(boolean defaultValue)</span>

Returns the boolean value of the scalar, if there is one, otherwise the specified default is returned.


---

