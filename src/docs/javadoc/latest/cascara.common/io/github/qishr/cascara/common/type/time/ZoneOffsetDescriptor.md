Package [io.github.qishr.cascara.common.type.time](index.md)

# Class ZoneOffsetDescriptor
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        [io.github.qishr.cascara.common.type.AbstractTypeDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)<[java.time.ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html)><br/>
                [io.github.qishr.cascara.common.type.AbstractScalarDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractScalarDescriptor.md)<[java.time.ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html)><br/>
                        io.github.qishr.cascara.common.type.time.ZoneOffsetDescriptor<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __ZoneOffsetDescriptor__<br/>extends [AbstractScalarDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractScalarDescriptor.md)<[ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html)>
</span>

java.time.ZoneOffset Descriptor


## Constructor Summary

| Constructor            | Description |
|------------------------|-------------|
| ZoneOffsetDescriptor() |             |



## Method Summary

| Modifier and Type                                                                                           | Method                                                                                                                                                                                                                                                  | Description |
|-------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public [ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html) | [toJvmType](#tojvmtype)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)                    |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)         | [toPrimitive](#toprimitive)([ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html) jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType) |             |
| public boolean                                                                                              | [validate](#validate)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector)                       |             |


### Methods inherited from [AbstractScalarDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractScalarDescriptor.md)

getFormat, formatError, populateSchema, getContentEncoding

### Methods inherited from [AbstractTypeDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)

getSchemaType, getServiceProperties, getJvmType


## Method Details

### toJvmType

<span style="font-family: monospace; font-size: 80%;">public [ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html) __toJvmType__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>




---

### toPrimitive

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toPrimitive__([ZoneOffset](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/time/ZoneOffset.html) jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>




---

### validate

<span style="font-family: monospace; font-size: 80%;">public boolean __validate__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector)</span>




---

