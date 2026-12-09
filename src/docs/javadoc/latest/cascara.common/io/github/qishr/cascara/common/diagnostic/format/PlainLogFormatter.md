Package [io.github.qishr.cascara.common.diagnostic.format](index.md)

# Class PlainLogFormatter
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.diagnostic.format.PlainLogFormatter<br/>
<br/>
All Implemented Interfaces:<br/>
    [LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md)

Direct Known Subtypes:<br/>
    [ColoredLogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/ColoredLogFormatter.md)


----

<span style="font-family: monospace; font-size: 80%;">public class __PlainLogFormatter__</span>


## Field Summary

| Modifier and Type                        | Field                       | Description |
|------------------------------------------|-----------------------------|-------------|
| protected static final DateTimeFormatter | [TIME_FORMAT](#time_format) |             |
| protected static final ZoneId            | [UTC](#utc)                 |             |
| protected LogFormatConfig                | [config](#config)           |             |
| protected long                           | [processId](#processid)     |             |



## Constructor Summary

| Constructor         | Description |
|---------------------|-------------|
| PlainLogFormatter() |             |



## Method Summary

| Modifier and Type                                                                                            | Method                                                                                                                                                                                                                                                                                                                                                                              | Description |
|--------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public [LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md) | [setConfig](#setconfig)([LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) config)                                                                                                                                                                                                                                         |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)          | [format](#format)([Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic)                                                                                                                                                                                                                                                            |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)          | [formatStackTrace](#formatstacktrace)([Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level, [StackTraceElement](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StackTraceElement.html)[] stackTrace, [Throwable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Throwable.html) cause) |             |
| protected void                                                                                               | [appendMessage](#appendmessage)([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic)                                                                                                                               |             |
| protected void                                                                                               | [formatLine](#formatline)([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) msgLine, int msgLineNumber)            |             |
| protected void                                                                                               | [appendSource](#appendsource)([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) source)                                                                                                                                   |             |
| protected void                                                                                               | [appendLevel](#appendlevel)([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level)                                                                                                                                       |             |
| protected void                                                                                               | [appendFrame](#appendframe)([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [StackTraceElement](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StackTraceElement.html) frame)                                                                                                                |             |



## Field Details

### TIME_FORMAT

<span style="font-family: monospace; font-size: 80%;">protected static final DateTimeFormatter __TIME_FORMAT__</span>




---

### UTC

<span style="font-family: monospace; font-size: 80%;">protected static final ZoneId __UTC__</span>




---

### config

<span style="font-family: monospace; font-size: 80%;">protected LogFormatConfig __config__</span>




---

### processId

<span style="font-family: monospace; font-size: 80%;">protected long __processId__</span>




---


## Method Details

### setConfig

<span style="font-family: monospace; font-size: 80%;">public [LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md) __setConfig__([LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) config)</span>



**Specified By:**

[LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md)


---

### format

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __format__([Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic)</span>



**Specified By:**

[LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md)


---

### formatStackTrace

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __formatStackTrace__([Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level, [StackTraceElement](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StackTraceElement.html)[] stackTrace, [Throwable](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Throwable.html) cause)</span>



**Specified By:**

[LogFormatter](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatter.md)


---

### appendMessage

<span style="font-family: monospace; font-size: 80%;">protected void __appendMessage__([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic)</span>




---

### formatLine

<span style="font-family: monospace; font-size: 80%;">protected void __formatLine__([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Diagnostic](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.md) diagnostic, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) msgLine, int msgLineNumber)</span>




---

### appendSource

<span style="font-family: monospace; font-size: 80%;">protected void __appendSource__([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) source)</span>




---

### appendLevel

<span style="font-family: monospace; font-size: 80%;">protected void __appendLevel__([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level)</span>




---

### appendFrame

<span style="font-family: monospace; font-size: 80%;">protected void __appendFrame__([StringBuilder](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StringBuilder.html) sb, [StackTraceElement](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/StackTraceElement.html) frame)</span>




---

