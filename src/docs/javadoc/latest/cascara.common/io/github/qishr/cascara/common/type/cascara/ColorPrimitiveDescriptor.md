Package [io.github.qishr.cascara.common.type.cascara](index.md)

# Class ColorPrimitiveDescriptor
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        [io.github.qishr.cascara.common.type.AbstractTypeDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)<[io.github.qishr.cascara.common.color.ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md)><br/>
                [io.github.qishr.cascara.common.type.AbstractPresentationDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractPresentationDescriptor.md)<[io.github.qishr.cascara.common.color.ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md), [io.github.qishr.cascara.common.color.ColorPresentation](../../../../../../../io/github/qishr/cascara/common/color/ColorPresentation.md)><br/>
                        io.github.qishr.cascara.common.type.cascara.ColorPrimitiveDescriptor<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __ColorPrimitiveDescriptor__<br/>extends [AbstractPresentationDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractPresentationDescriptor.md)<[ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md), [ColorPresentation](../../../../../../../io/github/qishr/cascara/common/color/ColorPresentation.md)>
</span>


## Constructor Summary

| Constructor                | Description |
|----------------------------|-------------|
| ColorPrimitiveDescriptor() |             |



## Method Summary

| Modifier and Type                                                                                    | Method                                                                                                                                                                                                                                                                                                                                                             | Description |
|------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public [ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) | [toJvmType](#tojvmtype)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)                                                                                                                               |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)  | [toPrimitive](#toprimitive)([ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType, [ColorPresentation](../../../../../../../io/github/qishr/cascara/common/color/ColorPresentation.md) presentation) |             |
| public boolean                                                                                       | [validate](#validate)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector)                                                                                                                                  |             |


### Methods inherited from [AbstractTypeDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractTypeDescriptor.md)

getSchemaType, getServiceProperties, getJvmType

### Methods inherited from [AbstractPresentationDescriptor](../../../../../../../io/github/qishr/cascara/common/type/AbstractPresentationDescriptor.md)

getFormat, formatError, populateSchema, getPresentationClass, getContentEncoding, toPrimitive


## Method Details

### toJvmType

<span style="font-family: monospace; font-size: 80%;">public [ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) __toJvmType__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType)</span>




---

### toPrimitive

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toPrimitive__([ColorPrimitive](../../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) jvmInstance, [Type](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/reflect/Type.html) jvmType, [ColorPresentation](../../../../../../../io/github/qishr/cascara/common/color/ColorPresentation.md) presentation)</span>




---

### validate

<span style="font-family: monospace; font-size: 80%;">public boolean __validate__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text, [Reporter](../../../../../../../io/github/qishr/cascara/common/diagnostic/report/Reporter.md) collector)</span>




---

