Package [io.github.qishr.cascara.common.color](index.md)

# Enum Ansi16Color
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        [java.lang.Enum](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Enum.html)<[io.github.qishr.cascara.common.color.Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)><br/>
                io.github.qishr.cascara.common.color.Ansi16Color<br/>
<br/>
All Implemented Interfaces:<br/>
    [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md)


----

<span style="font-family: monospace; font-size: 80%;">public final enum __Ansi16Color__<br/>extends [Enum](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Enum.html)<[Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)>
</span>


##Enum Constants

| Enum Constant                     | Description |
|-----------------------------------|-------------|
| [BLACK](#black)                   |             |
| [RED](#red)                       |             |
| [GREEN](#green)                   |             |
| [YELLOW](#yellow)                 |             |
| [BLUE](#blue)                     |             |
| [MAGENTA](#magenta)               |             |
| [CYAN](#cyan)                     |             |
| [WHITE](#white)                   |             |
| [BRIGHT_BLACK](#bright_black)     |             |
| [BRIGHT_RED](#bright_red)         |             |
| [BRIGHT_GREEN](#bright_green)     |             |
| [BRIGHT_YELLOW](#bright_yellow)   |             |
| [BRIGHT_BLUE](#bright_blue)       |             |
| [BRIGHT_MAGENTA](#bright_magenta) |             |
| [BRIGHT_CYAN](#bright_cyan)       |             |
| [BRIGHT_WHITE](#bright_white)     |             |
| [RESET](#reset)                   |             |



## Method Summary

| Modifier and Type                                                                                    | Method                                                                                                                 | Description |
|------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------|-------------|
| public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)[] | [values](#values)()                                                                                                    |             |
| public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)   | [valueOf](#valueof)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name) |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)  | [foreground](#foreground)()                                                                                            |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)  | [background](#background)()                                                                                            |             |
| public [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)              | [toRgbaColor](#torgbacolor)()                                                                                          |             |
| public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html)  | [toString](#tostring)()                                                                                                |             |
| public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)   | [nearest](#nearest)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)  |             |



## Enum Constant Details

### BLACK

public static final  BLACK




---

### RED

public static final  RED




---

### GREEN

public static final  GREEN




---

### YELLOW

public static final  YELLOW




---

### BLUE

public static final  BLUE




---

### MAGENTA

public static final  MAGENTA




---

### CYAN

public static final  CYAN




---

### WHITE

public static final  WHITE




---

### BRIGHT_BLACK

public static final  BRIGHT_BLACK




---

### BRIGHT_RED

public static final  BRIGHT_RED




---

### BRIGHT_GREEN

public static final  BRIGHT_GREEN




---

### BRIGHT_YELLOW

public static final  BRIGHT_YELLOW




---

### BRIGHT_BLUE

public static final  BRIGHT_BLUE




---

### BRIGHT_MAGENTA

public static final  BRIGHT_MAGENTA




---

### BRIGHT_CYAN

public static final  BRIGHT_CYAN




---

### BRIGHT_WHITE

public static final  BRIGHT_WHITE




---

### RESET

public static final  RESET




---


## Method Details

### values

<span style="font-family: monospace; font-size: 80%;">public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)[] __values__()</span>




---

### valueOf

<span style="font-family: monospace; font-size: 80%;">public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md) __valueOf__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) name)</span>




---

### foreground

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __foreground__()</span>




---

### background

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __background__()</span>




---

### toRgbaColor

<span style="font-family: monospace; font-size: 80%;">public [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __toRgbaColor__()</span>



**Specified By:**

[ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md)


---

### toString

<span style="font-family: monospace; font-size: 80%;">public [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toString__()</span>



**Specified By:**

[ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md)

**Overrides:**

[Enum](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Enum.html#tostring)


---

### nearest

<span style="font-family: monospace; font-size: 80%;">public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md) __nearest__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

