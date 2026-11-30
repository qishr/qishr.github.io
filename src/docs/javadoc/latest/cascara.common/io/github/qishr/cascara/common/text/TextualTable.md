Package [io.github.qishr.cascara.common.text](index.md)

# Class TextualTable
[java.lang.Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)<br/>
        io.github.qishr.cascara.common.text.TextualTable<br/>
<br/>

----

<span style="font-family: monospace; font-size: 80%;">public class __TextualTable__</span>

A utility class for creating text-based tables.This class allows adding columns with headings and rows with data.
It automatically calculates column widths to align the table content.


## Constructor Summary

| Constructor    | Description                |
|----------------|----------------------------|
| TextualTable() | Constructs an empty Table. |



## Method Summary

| Modifier and Type                                                                            | Method                                                                                                                                              | Description                                                                  |
|----------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------|
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [setShowHeaders](#setshowheaders)(boolean v)                                                                                                        |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [setStyle](#setstyle)([Style](../../../../../../io/github/qishr/cascara/common/text/TextualTable.Style.md) style)                                   |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [setMaxColumnWidth](#setmaxcolumnwidth)(int n)                                                                                                      |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [setBorderColor](#setbordercolor)([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)                 |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [setAnsiEscapeHandling](#setansiescapehandling)([EscapeHandling](../../../../../../io/github/qishr/cascara/common/text/EscapeHandling.md) handling) |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [addColumn](#addcolumn)([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) headerText)                    | Adds a column with the specified heading to the table.                       |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [addRow](#addrow)([TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md) row)                                          |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [addRow](#addrow)([Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)[] values)                            | Adds a row of data to the table.                                             |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [render](#render)([PrintStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/PrintStream.html) stream)                      |                                                                              |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [render](#render)([Writer](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/Writer.html) writer)                                | Renders the table as text without any indentation.                           |
| public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) | [render](#render)([Writer](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/Writer.html) writer, int indent)                    | Renders the table as text with a given indentation level (number of spaces). |



## Method Details

### setShowHeaders

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __setShowHeaders__(boolean v)</span>



**Returns:**

The table (this) to allow method chaining.


---

### setStyle

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __setStyle__([Style](../../../../../../io/github/qishr/cascara/common/text/TextualTable.Style.md) style)</span>



**Returns:**

The table (this) to allow method chaining.


---

### setMaxColumnWidth

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __setMaxColumnWidth__(int n)</span>



**Returns:**

The table (this) to allow method chaining.


---

### setBorderColor

<span style="font-family: monospace; font-size: 80%;">@io.github.qishr.cascara.common.annotation.Experimental<br/>
public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __setBorderColor__([ColorPrimitive](../../../../../../io/github/qishr/cascara/common/color/ColorPrimitive.md) color)</span>



**Returns:**

The table (this) to allow method chaining.


---

### setAnsiEscapeHandling

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __setAnsiEscapeHandling__([EscapeHandling](../../../../../../io/github/qishr/cascara/common/text/EscapeHandling.md) handling)</span>




---

### addColumn

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __addColumn__([String](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/String.html) headerText)</span>

Adds a column with the specified heading to the table.

**Parameters:**

`headerText` - String to be used as the column heading.

**Returns:**

The table (this) to allow method chaining.


---

### addRow

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __addRow__([TabularData](../../../../../../io/github/qishr/cascara/common/util/TabularData.md) row)</span>



**Returns:**

The table (this) to allow method chaining.


---

### addRow

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __addRow__([Object](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/lang/Object.html)[] values)</span>

Adds a row of data to the table.The number of values should match or be less than the number of columns.

**Parameters:**

`values` - One or more objects representing the data for this row.

**Returns:**

The table (this) to allow method chaining.


---

### render

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __render__([PrintStream](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/PrintStream.html) stream)</span>



**Throws:**

[IOException](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/IOException.html)


---

### render

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __render__([Writer](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/Writer.html) writer)</span>

Renders the table as text without any indentation.

**Parameters:**

`writer` - The Writer to output text to.

**Returns:**

The table (this) to allow method chaining.

**Throws:**

[IOException](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/IOException.html)


---

### render

<span style="font-family: monospace; font-size: 80%;">public [TextualTable](../../../../../../io/github/qishr/cascara/common/text/TextualTable.md) __render__([Writer](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/Writer.html) writer, int indent)</span>

Renders the table as text with a given indentation level (number of spaces).

**Parameters:**

`writer` - The Writer to output text to.

`indent` - The number of spaces to indent each line.

**Throws:**

[IOException](https://docs.oracle.com/en/java/javase/24/docs/api/java.base/java/io/IOException.html)


---

