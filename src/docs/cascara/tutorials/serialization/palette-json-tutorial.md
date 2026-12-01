---
tags:
  - Color
  - Serialization
---

# Custom TypeSerializer Guide: Integrating PaletteJSON with Cascara

The Cascara serialization framework provides a flexible type system for mapping domain objects to structural representations such as JSON and YAML. While simple string format shifts (such as alternating between `#HEX`, `rgba(...)`, and `hsla(...)`) can be configured using [`PresentationDescriptor`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/type/PresentationDescriptor.md) or the [`@FormatPresentation`](../../../javadoc/latest/cascara.common.annotation/io/github/qishr/cascara/common/annotation/FormatPresentation.md) annotation, custom structural transformations require implementing the [`TypeSerializer<T>`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/type/TypeSerializer.md) interface.

This guide demonstrates how to author, register, and execute a custom `TypeSerializer` for [`ColorPrimitive`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/color/ColorPrimitive.md) that adheres to the Pedro Innecco **[PaletteJSON](https://palettejson.org/) v0.1** specification. By mapping between Cascara's `ColorPrimitive` domain type and PaletteJSON's structured map nodes, you will enable full round-trip serialization between Java objects and multi-gamut JSON palette containers.

---

## 1. Architectural Context: Presentation vs. AST Serialization

Before building a custom serializer, it is essential to understand when to use standard presentation overrides versus when a full AST `TypeSerializer` is required:

* **Presentation Overrides (`PresentionDescriptor` / `@FormatPresentation`)**: Appropriate when a primitive value remains a **scalar string**, but its textual rendering changes (e.g., configuring `-Dcascara.type.presentation.color=rgba` via `TypeConfig`).
* **Custom AST Serializers (`TypeSerializer<T>`)**: Necessary when altering the **underlying AST topology itself**—such as transforming a scalar color into a PaletteJSON object node containing metadata, component arrays (`[r, g, b, a]`), and alternate color space representations (`altRepresentations`).

---

## 2. Implementing `PaletteJsonColorSerializer`

The `TypeSerializer<T>` interface works alongside `AbstractTypeDescriptor<T>` to construct or inspect abstract syntax tree (AST) nodes during processing.

To construct AST nodes fluently without manual node instantiations, Cascara provides generic AST helpers:

* [`GenericAstMap`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/lang/generic/GenericAstMap.md): Represents structured dictionary/object nodes (`{ "key": value }`).
* [`GenericAstSequence`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/lang/generic/GenericAstSequence.md): Represents array/sequence nodes (`[ item1, item2 ]`).
* [`GenericAstScalar`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/lang/generic/GenericAstScalar.md): Wraps primitive scalar values (`String`, `Number`, `Boolean`).

### Custom Serializer Implementation

[View on GitHub](https://github.com/qishr/cascara-docs-examples/blob/main/examples/lang/src/main/java/examples/lang/custom/PaletteJsonColorSerializer.java)

```java
--8<-- "examples/lang/custom/PaletteJsonColorSerializer.java"
```

---

## 3. Registering Custom Serializers via SPL

Cascara uses a unified [Service Provider Layer](../../service-provider-layer/index.md) ([`SPL`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/service/SPL.md)) to manage type descriptors and language processors. To register a custom serializer globally across all serializer instances, register it with `SPL.getRoot()` prior to performing serialization operations:

```java
SPL.getRoot().registerClass(PaletteJsonColorSerializer.class);
```

When [`@Priority(Priority.HIGH)`](../../../javadoc/latest/cascara.common.annotation/io/github/qishr/cascara/common/annotation/Priority.md) is present on your serializer class, Cascara automatically prefers your custom implementation over standard default descriptors for matching types.

---

## 4. Outbound Serialization Example

The following example registers the custom serializer and serializes an instance of [`Ansi16Color.GREEN`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/color/Ansi16Color.md) to JSON.

[View on GitHub](https://github.com/qishr/cascara-docs-examples/blob/main/examples/lang/src/main/java/examples/lang/json/ColorSerialize.java)

```java
--8<-- "examples/lang/json/ColorSerialize.java"
```

### Generated JSON Output

Running `./gradlew :examples:lang:run -Pmain=json.ColorSerialize` produces the following PaletteJSON v0.1 compliant output:

```json
{
  "hex": "#1BC702",
  "colorRepresentation": "sRGB",
  "components": [
    4.152249134948097E-4,
    0.0030603613994617455,
    3.075740099961553E-5,
    1
  ],
  "altRepresentations": [
    {
      "colorRepresentation": "HSL",
      "components": [
        112.38578680203045,
        0.9899497487437187,
        0.7803921568627451,
        1
      ]
    }
  ]
}
```

---

## 5. Inbound Deserialization Example

The deserializer dynamically parses incoming AST nodes. It accommodates full PaletteJSON color objects, bare component arrays, or raw hex scalar strings.

[View on GitHub](https://github.com/qishr/cascara-docs-examples/blob/main/examples/lang/src/main/java/examples/lang/json/ColorDeserialize.java)

```java
--8<-- "examples/lang/json/ColorDeserialize.java"
```

### Verified Execution Output

Running `./gradlew :examples:lang:run -Pmain=json.ColorDeserialize` outputs:

```text
Deserialized ColorPrimitive: rgba(27, 199, 2, 1.0)
sRGB Channels -> R: 27, G: 199, B: 2, Alpha: 1.00
```

---

## 6. Summary of Best Practices

When developing custom AST serializers for Cascara:

1. **Use Fluent Generic Nodes**: Prefer `GenericAstMap` and `GenericAstSequence` for building AST structures cleanly in Java.
2. **Handle Multiple Input Patterns**: Support object maps, component arrays, and scalar strings in `deserialize()` to maximize compatibility across heterogeneous JSON sources.
3. **Auto Registration**: Choose between the custom serializer being automatically registered by default, or suppressing auto-discovery by annotating the class with [`@NoAutoRegistration`](../../../javadoc/latest/cascara.common.annotation/io/github/qishr/cascara/common/annotation/NoAutoRegistration.md).
4. **Set High Priority**: Annotate user override descriptors with `@Priority(Priority.HIGH)` so Cascara prefers them over standard primitive handlers.
5. **Leverage Service Provider Layer**: For descriptors annotated with `@NoAutoRegistration`:
    - Register descriptors via the SPL `registerClass()` method during application initialization to apply custom serializers framework-wide.
    - Register descriptors via the serializer's [`registerTypeDescriptor()`](../../../javadoc/latest/cascara.common/io/github/qishr/cascara/common/lang/processor/Serializer.md#registertypedescriptor) method for use only with one serializer instance.
