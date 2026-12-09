Package [io.github.qishr.cascara.common.property](index.md)

# Class Properties
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.property.Properties<br/>
<br/>
All Implemented Interfaces:<br/>
    [TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md), [Duplicable](../../../../../../io/github/qishr/cascara/common/util/Duplicable.md)<[Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)>, [Iterable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Iterable.html)<[Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?>>


----

<span style="font-family: monospace; font-size: 80%;">public class __Properties__</span>


## Nested Class Summary

| Modifier and Type | Class                                                                                             | Description |
|-------------------|---------------------------------------------------------------------------------------------------|-------------|
| public static     | [io.github.qishr.cascara.common.property.Properties.PropertyParser](Properties.PropertyParser.md) |             |



## Constructor Summary

| Constructor                                                                                                                                                                                                          | Description |
|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| Properties()                                                                                                                                                                                                         |             |
| Properties([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<? extends [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?>> propertyClass) |             |



## Method Summary

| Modifier and Type                                                                                       | Method                                                                                                                                                                                                                                | Description                     |
|---------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|---------------------------------|
| public [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)                | [createProperty](#createproperty)()                                                                                                                                                                                                   |                                 |
| public int                                                                                              | [size](#size)()                                                                                                                                                                                                                       |                                 |
| public boolean                                                                                          | [containsKey](#containskey)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) k)                                                                                                           |                                 |
| public [Map](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Map.html)           | [getValuesMap](#getvaluesmap)()                                                                                                                                                                                                       |                                 |
| public [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)         | [asList](#aslist)()                                                                                                                                                                                                                   |                                 |
| public [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)                | [getProperty](#getproperty)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                        |                                 |
| public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)     | [getValue](#getvalue)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                              |                                 |
| public C                                                                                                | [get](#get)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<C> enumClass, [PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name)       |                                 |
| public C                                                                                                | [get](#get)([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<C> valueEnum, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)               |                                 |
| public T                                                                                                | [get](#get)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                                        |                                 |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)     | [getString](#getstring)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name)                                                                                                    |                                 |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)     | [getString](#getstring)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)                                                                                                            |                                 |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)     | [getString](#getstring)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) defaultValue) |                                 |
| public int                                                                                              | [getInt](#getint)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, int defaultValue)                                                                                        |                                 |
| public int                                                                                              | [getInt](#getint)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, int defaultValue)                                                                                                |                                 |
| public long                                                                                             | [getLong](#getlong)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, long defaultValue)                                                                                     |                                 |
| public long                                                                                             | [getLong](#getlong)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, long defaultValue)                                                                                             |                                 |
| public double                                                                                           | [getDouble](#getdouble)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, double defaultValue)                                                                               |                                 |
| public double                                                                                           | [getDouble](#getdouble)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, double defaultValue)                                                                                       |                                 |
| public boolean                                                                                          | [getBoolean](#getboolean)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, boolean defaultValue)                                                                            |                                 |
| public boolean                                                                                          | [getBoolean](#getboolean)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, boolean defaultValue)                                                                                    |                                 |
| public double                                                                                           | [getNumber](#getnumber)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, double defaultValue)                                                                               | For consistency with JSONSchema |
| public double                                                                                           | [getNumber](#getnumber)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, double defaultValue)                                                                                       | For consistency with JSONSchema |
| public long                                                                                             | [getInteger](#getinteger)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, long defaultValue)                                                                               | For consistency with JSONSchema |
| public long                                                                                             | [getInteger](#getinteger)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, long defaultValue)                                                                                       | For consistency with JSONSchema |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [set](#set)([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) value)            |                                 |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [set](#set)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) value)                    |                                 |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [addAll](#addall)([Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) properties)                                                                                                                   | Copies                          |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [addAll](#addall)([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<? extends [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?>> properties)                | Copies                          |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [add](#add)([Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?> property)                                                                                                                            |                                 |
| public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)[]   | [getValues](#getvalues)()                                                                                                                                                                                                             |                                 |
| public void                                                                                             | [remove](#remove)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) k)                                                                                                                     |                                 |
| public void                                                                                             | [remove](#remove)([Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?> property)                                                                                                                      |                                 |
| public void                                                                                             | [clear](#clear)()                                                                                                                                                                                                                     |                                 |
| public boolean                                                                                          | [isEmpty](#isempty)()                                                                                                                                                                                                                 |                                 |
| public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)            | [duplicate](#duplicate)()                                                                                                                                                                                                             |                                 |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)     | [toString](#tostring)()                                                                                                                                                                                                               |                                 |
| public [Iterator](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Iterator.html) | [iterator](#iterator)()                                                                                                                                                                                                               | Returns Iterator instance       |
| public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)     | [fromSystemProperties](#fromsystemproperties)()                                                                                                                                                                                       |                                 |
| public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)     | [parse](#parse)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text)                                                                                                                    |                                 |
| public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)     | [fromFile](#fromfile)([Path](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/nio/file/Path.html) path)                                                                                                              |                                 |
| public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md)     | [fromStream](#fromstream)([InputStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/InputStream.html) is)                                                                                                    |                                 |



## Method Details

### createProperty

<span style="font-family: monospace; font-size: 80%;">public [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md) __createProperty__()</span>




---

### size

<span style="font-family: monospace; font-size: 80%;">public int __size__()</span>




---

### containsKey

<span style="font-family: monospace; font-size: 80%;">public boolean __containsKey__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) k)</span>




---

### getValuesMap

<span style="font-family: monospace; font-size: 80%;">public [Map](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Map.html) __getValuesMap__()</span>



**Specified By:**

[TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md)


---

### asList

<span style="font-family: monospace; font-size: 80%;">public [List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html) __asList__()</span>




---

### getProperty

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md) __getProperty__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### getValue

<span style="font-family: monospace; font-size: 80%;">public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) __getValue__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>



**Specified By:**

[TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md)


---

### get

<span style="font-family: monospace; font-size: 80%;">public C __get__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<C> enumClass, [PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name)</span>




---

### get

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Experimental<br/>
public C __get__([Class](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Class.html)<C> valueEnum, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### get

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public T __get__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### getString

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getString__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name)</span>




---

### getString

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Nullable<br/>
public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getString__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>



**Specified By:**

[TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md)


---

### getString

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __getString__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) defaultValue)</span>




---

### getInt

<span style="font-family: monospace; font-size: 80%;">public int __getInt__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, int defaultValue)</span>




---

### getInt

<span style="font-family: monospace; font-size: 80%;">public int __getInt__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, int defaultValue)</span>




---

### getLong

<span style="font-family: monospace; font-size: 80%;">public long __getLong__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, long defaultValue)</span>




---

### getLong

<span style="font-family: monospace; font-size: 80%;">public long __getLong__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, long defaultValue)</span>




---

### getDouble

<span style="font-family: monospace; font-size: 80%;">public double __getDouble__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, double defaultValue)</span>




---

### getDouble

<span style="font-family: monospace; font-size: 80%;">public double __getDouble__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, double defaultValue)</span>




---

### getBoolean

<span style="font-family: monospace; font-size: 80%;">public boolean __getBoolean__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, boolean defaultValue)</span>




---

### getBoolean

<span style="font-family: monospace; font-size: 80%;">public boolean __getBoolean__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, boolean defaultValue)</span>




---

### getNumber

<span style="font-family: monospace; font-size: 80%;">public double __getNumber__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, double defaultValue)</span>

For consistency with JSONSchema


---

### getNumber

<span style="font-family: monospace; font-size: 80%;">public double __getNumber__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, double defaultValue)</span>

For consistency with JSONSchema


---

### getInteger

<span style="font-family: monospace; font-size: 80%;">public long __getInteger__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, long defaultValue)</span>

For consistency with JSONSchema


---

### getInteger

<span style="font-family: monospace; font-size: 80%;">public long __getInteger__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, long defaultValue)</span>

For consistency with JSONSchema


---

### set

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __set__([PropertyName](../../../../../../io/github/qishr/cascara/common/property/Properties.PropertyName.md) name, [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) value)</span>




---

### set

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __set__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name, [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html) value)</span>




---

### addAll

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __addAll__([Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) properties)</span>

Copies


---

### addAll

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __addAll__([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<? extends [Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?>> properties)</span>

Copies


---

### add

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __add__([Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?> property)</span>




---

### getValues

<span style="font-family: monospace; font-size: 80%;">public [Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)[] __getValues__()</span>



**Specified By:**

[TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md)


---

### remove

<span style="font-family: monospace; font-size: 80%;">public void __remove__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) k)</span>




---

### remove

<span style="font-family: monospace; font-size: 80%;">public void __remove__([Property](../../../../../../io/github/qishr/cascara/common/property/Property.md)<?> property)</span>




---

### clear

<span style="font-family: monospace; font-size: 80%;">public void __clear__()</span>




---

### isEmpty

<span style="font-family: monospace; font-size: 80%;">public boolean __isEmpty__()</span>




---

### duplicate

<span style="font-family: monospace; font-size: 80%;">public [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __duplicate__()</span>



**Specified By:**

[Duplicable](../../../../../../io/github/qishr/cascara/common/util/Duplicable.md)


---

### toString

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toString__()</span>



**Overrides:**

[Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html#tostring)


---

### iterator

<span style="font-family: monospace; font-size: 80%;">public [Iterator](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/Iterator.html) __iterator__()</span>

Returns Iterator instance

**Specified By:**

[Iterable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Iterable.html)


---

### fromSystemProperties

<span style="font-family: monospace; font-size: 80%;">public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __fromSystemProperties__()</span>




---

### parse

<span style="font-family: monospace; font-size: 80%;">public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __parse__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) text)</span>




---

### fromFile

<span style="font-family: monospace; font-size: 80%;">public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __fromFile__([Path](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/nio/file/Path.html) path)</span>



**Throws:**

[IOException](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/IOException.html)


---

### fromStream

<span style="font-family: monospace; font-size: 80%;">public static [Properties](../../../../../../io/github/qishr/cascara/common/property/Properties.md) __fromStream__([InputStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/InputStream.html) is)</span>



**Throws:**

[IOException](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/IOException.html)


---

