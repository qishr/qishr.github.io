Package [io.github.qishr.cascara.common.color](index.md)

# Class ColorUtils
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.color.ColorUtils<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __ColorUtils__</span>


## Method Summary

| Modifier and Type                                                                                          | Method                                                                                                                                                                                                                                            | Description                                                                                                       |
|------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------|
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [toHsbaColor](#tohsbacolor)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                     |                                                                                                                   |
| public static [HslaColor](../../../../../../io/github/qishr/cascara/common/color/HslaColor.md)             | [toHslaColor](#tohslacolor)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                     |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [toRgbaColor](#torgbacolor)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                     |                                                                                                                   |
| public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md)         | [toAnsi16Color](#toansi16color)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                 |                                                                                                                   |
| public static [Ansi256Color](../../../../../../io/github/qishr/cascara/common/color/Ansi256Color.md)       | [toAnsi256Color](#toansi256color)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                               |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toRgbHex](#torgbhex)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                           |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toRgbaHex](#torgbahex)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                         |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toAnsiTrueColor](#toansitruecolor)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) foreground, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) background) |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toAnsiForeground](#toansiforeground)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                           |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toAnsiBackground](#toansibackground)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                           |                                                                                                                   |
| public static [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md)   | [toColor](#tocolor)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) colorString)                                                                                                                     |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [toRgbaColor](#torgbacolor)([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<[Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)> components)                    |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [toHsbaColor](#tohsbacolor)([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<[Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)> components)                    |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [toHsbaColor](#tohsbacolor)(int red, int green, int blue, double alpha)                                                                                                                                                                           |                                                                                                                   |
| public static [HslaColor](../../../../../../io/github/qishr/cascara/common/color/HslaColor.md)             | [toHslaColor](#tohslacolor)(int red, int green, int blue, double alpha)                                                                                                                                                                           |                                                                                                                   |
| public static double                                                                                       | [relativeLuminance](#relativeluminance)([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color)                                                                                                                   | Gets the relative luminance of an RGB color, this is useful in determining the contrast ratio between two colors. |
| public static double                                                                                       | [contrastRatio](#contrastratio)(double luminance1, double luminance2)                                                                                                                                                                             |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [lerp](#lerp)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) a, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) b, double t)                               | RGB interpolation                                                                                                 |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [lerp](#lerp)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) a, [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) b, double t)                                                   | Hue interpolation                                                                                                 |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [brighten](#brighten)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                           |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [brighten](#brighten)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)                                                                                                                                     |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [darken](#darken)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                               |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [darken](#darken)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)                                                                                                                                         |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [saturate](#saturate)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                           |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [saturate](#saturate)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)                                                                                                                                     |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [desaturate](#desaturate)([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color)                                                                                                                                 |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [desaturate](#desaturate)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)                                                                                                                                 |                                                                                                                   |
| public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md)             | [deriveColor](#derivecolor)([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color, double hueShift, double saturationFactor, double brightnessFactor, double opacityFactor)                                      |                                                                                                                   |
| public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md)             | [deriveColor](#derivecolor)([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color, double hueShift, double saturationFactor, double brightnessFactor, double opacityFactor)                                      |                                                                                                                   |
| public static void                                                                                         | [copy](#copy)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) from, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) to)                                     |                                                                                                                   |
| public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) | [toAnsiString](#toansistring)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                                                                                                                   |                                                                                                                   |



## Method Details

### toHsbaColor

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __toHsbaColor__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toHslaColor

<span style="font-family: monospace; font-size: 80%;">public static [HslaColor](../../../../../../io/github/qishr/cascara/common/color/HslaColor.md) __toHslaColor__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toRgbaColor

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __toRgbaColor__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toAnsi16Color

<span style="font-family: monospace; font-size: 80%;">public static [Ansi16Color](../../../../../../io/github/qishr/cascara/common/color/Ansi16Color.md) __toAnsi16Color__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toAnsi256Color

<span style="font-family: monospace; font-size: 80%;">public static [Ansi256Color](../../../../../../io/github/qishr/cascara/common/color/Ansi256Color.md) __toAnsi256Color__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toRgbHex

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toRgbHex__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toRgbaHex

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toRgbaHex__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toAnsiTrueColor

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toAnsiTrueColor__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) foreground, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) background)</span>




---

### toAnsiForeground

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toAnsiForeground__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toAnsiBackground

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toAnsiBackground__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### toColor

<span style="font-family: monospace; font-size: 80%;">public static [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) __toColor__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) colorString)</span>




---

### toRgbaColor

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __toRgbaColor__([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<[Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)> components)</span>




---

### toHsbaColor

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __toHsbaColor__([List](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/util/List.html)<[Number](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Number.html)> components)</span>




---

### toHsbaColor

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __toHsbaColor__(int red, int green, int blue, double alpha)</span>




---

### toHslaColor

<span style="font-family: monospace; font-size: 80%;">public static [HslaColor](../../../../../../io/github/qishr/cascara/common/color/HslaColor.md) __toHslaColor__(int red, int green, int blue, double alpha)</span>




---

### relativeLuminance

<span style="font-family: monospace; font-size: 80%;">public static double __relativeLuminance__([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color)</span>

Gets the relative luminance of an RGB color, this is useful in determining the contrast ratio
between two colors.

**Parameters:**

`color` - The color.


---

### contrastRatio

<span style="font-family: monospace; font-size: 80%;">public static double __contrastRatio__(double luminance1, double luminance2)</span>




---

### lerp

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __lerp__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) a, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) b, double t)</span>

RGB interpolation


---

### lerp

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __lerp__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) a, [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) b, double t)</span>

Hue interpolation


---

### brighten

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __brighten__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### brighten

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __brighten__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)</span>




---

### darken

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __darken__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### darken

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __darken__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)</span>




---

### saturate

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __saturate__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

### saturate

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __saturate__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)</span>




---

### desaturate

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __desaturate__([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color)</span>




---

### desaturate

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __desaturate__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color)</span>




---

### deriveColor

<span style="font-family: monospace; font-size: 80%;">public static [RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) __deriveColor__([RgbaColor](../../../../../../io/github/qishr/cascara/common/color/RgbaColor.md) color, double hueShift, double saturationFactor, double brightnessFactor, double opacityFactor)</span>




---

### deriveColor

<span style="font-family: monospace; font-size: 80%;">public static [HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) __deriveColor__([HsbaColor](../../../../../../io/github/qishr/cascara/common/color/HsbaColor.md) color, double hueShift, double saturationFactor, double brightnessFactor, double opacityFactor)</span>




---

### copy

<span style="font-family: monospace; font-size: 80%;">public static void __copy__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) from, [ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) to)</span>




---

### toAnsiString

<span style="font-family: monospace; font-size: 80%;">public static [String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) __toAnsiString__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>




---

