Package [io.github.qishr.cascara.common.diagnostic.format](index.md)

# Class LogFormatConfig
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        [io.github.qishr.cascara.common.util.Config](../../../../../../../io/github/qishr/cascara/common/util/Config.md)<br/>
                io.github.qishr.cascara.common.diagnostic.format.LogFormatConfig<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Experimental<br/>
public class __LogFormatConfig__<br/>extends [Config](../../../../../../../io/github/qishr/cascara/common/util/Config.md)
</span>


## Constructor Summary

| Constructor       | Description |
|-------------------|-------------|
| LogFormatConfig() |             |



## Method Summary

| Modifier and Type                                                                                                         | Method                                                                                                                                       | Description |
|---------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------|-------------|
| public static [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) | [get](#get)()                                                                                                                                |             |
| public static [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) | [get](#get)([InputStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/InputStream.html) is)                         |             |
| public boolean                                                                                                            | [prefixEveryLine](#prefixeveryline)()                                                                                                        |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setPrefixEveryLine](#setprefixeveryline)(boolean b)                                                                                         |             |
| public boolean                                                                                                            | [includeStackTrace](#includestacktrace)()                                                                                                    |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludeStackTrace](#setincludestacktrace)(boolean b)                                                                                     |             |
| public [Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md)                        | [getStackTraceLevel](#getstacktracelevel)()                                                                                                  |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setStackTraceLevel](#setstacktracelevel)([Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level) |             |
| public boolean                                                                                                            | [includeProblemCodes](#includeproblemcodes)()                                                                                                |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludeProblemCodes](#setincludeproblemcodes)(boolean b)                                                                                 |             |
| public boolean                                                                                                            | [includeTime](#includetime)()                                                                                                                |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludeTime](#setincludetime)(boolean b)                                                                                                 |             |
| public boolean                                                                                                            | [includePid](#includepid)()                                                                                                                  |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludePid](#setincludepid)(boolean b)                                                                                                   |             |
| public boolean                                                                                                            | [includeThread](#includethread)()                                                                                                            |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludeThread](#setincludethread)(boolean b)                                                                                             |             |
| public boolean                                                                                                            | [includeSource](#includesource)()                                                                                                            |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setIncludeSource](#setincludesource)(boolean b)                                                                                             |             |
| public boolean                                                                                                            | [useSimpleClassName](#usesimpleclassname)()                                                                                                  |             |
| public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md)        | [setUseSimpleClassName](#setusesimpleclassname)(boolean b)                                                                                   |             |


### Methods inherited from [Config](../../../../../../../io/github/qishr/cascara/common/util/Config.md)

ensureInitialized, get, get, get, getAllSettings, getPropertiesPath, getAppliedSettings, init, setFileSystem, getNamespace


## Method Details

### get

<span style="font-family: monospace; font-size: 80%;">public static [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __get__()</span>




---

### get

<span style="font-family: monospace; font-size: 80%;">public static [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __get__([InputStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/InputStream.html) is)</span>




---

### prefixEveryLine

<span style="font-family: monospace; font-size: 80%;">public boolean __prefixEveryLine__()</span>




---

### setPrefixEveryLine

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setPrefixEveryLine__(boolean b)</span>




---

### includeStackTrace

<span style="font-family: monospace; font-size: 80%;">public boolean __includeStackTrace__()</span>




---

### setIncludeStackTrace

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludeStackTrace__(boolean b)</span>




---

### getStackTraceLevel

<span style="font-family: monospace; font-size: 80%;">public [Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) __getStackTraceLevel__()</span>




---

### setStackTraceLevel

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setStackTraceLevel__([Level](../../../../../../../io/github/qishr/cascara/common/diagnostic/Diagnostic.Level.md) level)</span>




---

### includeProblemCodes

<span style="font-family: monospace; font-size: 80%;">public boolean __includeProblemCodes__()</span>




---

### setIncludeProblemCodes

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludeProblemCodes__(boolean b)</span>




---

### includeTime

<span style="font-family: monospace; font-size: 80%;">public boolean __includeTime__()</span>




---

### setIncludeTime

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludeTime__(boolean b)</span>




---

### includePid

<span style="font-family: monospace; font-size: 80%;">public boolean __includePid__()</span>




---

### setIncludePid

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludePid__(boolean b)</span>




---

### includeThread

<span style="font-family: monospace; font-size: 80%;">public boolean __includeThread__()</span>




---

### setIncludeThread

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludeThread__(boolean b)</span>




---

### includeSource

<span style="font-family: monospace; font-size: 80%;">public boolean __includeSource__()</span>




---

### setIncludeSource

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setIncludeSource__(boolean b)</span>




---

### useSimpleClassName

<span style="font-family: monospace; font-size: 80%;">public boolean __useSimpleClassName__()</span>




---

### setUseSimpleClassName

<span style="font-family: monospace; font-size: 80%;">public [LogFormatConfig](../../../../../../../io/github/qishr/cascara/common/diagnostic/format/LogFormatConfig.md) __setUseSimpleClassName__(boolean b)</span>




---

