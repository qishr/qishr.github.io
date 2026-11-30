Package [io.github.qishr.cascara.common.annotation](index.md)

# Annotation Interface ConfigSetting
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.annotation.ConfigSetting<br/>
<br/>
All Implemented Interfaces:<br/>
    [Annotation](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/annotation/Annotation.html)


----

<span style="font-family: monospace; font-size: 80%;">@java.lang.annotation.Retention(RUNTIME)<br/>
@java.lang.annotation.Target(FIELD)<br/>
public @interface __ConfigSetting__</span>


## Method Summary

| Modifier and Type                                                                                               | Method                    | Description |
|-----------------------------------------------------------------------------------------------------------------|---------------------------|-------------|
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)    | [name](#name)()           |             |
| public abstract [Source](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Source.md)[] | [include](#include)()     |             |
| public abstract [Source](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Source.md)[] | [exclude](#exclude)()     |             |
| public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)    | [delimiter](#delimiter)() |             |
| public abstract [Op](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Op.md)           | [operation](#operation)() |             |



## Method Details

### name

<span style="font-family: monospace; font-size: 80%;">public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __name__()</span>




---

### include

<span style="font-family: monospace; font-size: 80%;">public abstract [Source](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Source.md)[] __include__()</span>




---

### exclude

<span style="font-family: monospace; font-size: 80%;">public abstract [Source](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Source.md)[] __exclude__()</span>




---

### delimiter

<span style="font-family: monospace; font-size: 80%;">public abstract [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __delimiter__()</span>




---

### operation

<span style="font-family: monospace; font-size: 80%;">public abstract [Op](../../../../../../io/github/qishr/cascara/common/annotation/ConfigSetting.Op.md) __operation__()</span>




---

