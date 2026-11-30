# Custom TypeSerializer Guide: Integrating PaletteJSON with Cascara

The Cascara serialization framework provides a flexible type system for mapping domain objects to structural representations such as JSON, YAML, and XML. While simple string format shifts (such as alternating between `#HEX`, `rgb(...)`, and `hsl(...)`) can be configured using `PresentingDescriptor` or the `@FormatPresentation` annotation, custom structural transformations require implementing the `TypeSerializer<T>` interface.

This guide demonstrates how to author, register, and execute a custom `TypeSerializer` for `ColorPrimitive` that adheres to the Pedro Innecco **PaletteJSON v0.1** specification. By mapping between Cascara's internal `ColorPrimitive` domain type and PaletteJSON's structured map nodes, you will enable full round-trip serialization between Java objects and multi-gamut JSON palette containers.

---

## 1. Architectural Context: Presentation vs. AST Serialization

Before building a custom serializer, it is essential to understand when to use standard presentation overrides versus when a full AST `TypeSerializer` is required:

* **Presentation Overrides (`PresentingDescriptor` / `@FormatPresentation`)**: Appropriate when a primitive value remains a **scalar string**, but its textual rendering changes (e.g., configuring `-Dcascara.type.presentation.color=rgba` via `TypeConfig`).
* **Custom AST Serializers (`TypeSerializer<T>`)**: Necessary when altering the **underlying AST topology itself**—such as transforming a scalar color into a PaletteJSON object node containing metadata, component arrays (`[r, g, b, a]`), and alternate color space representations (`altRepresentations`).

---

## 2. Implementing `PaletteJsonObjectColorSerializer`

The `TypeSerializer<T>` interface works alongside `AbstractTypeDescriptor<T>` to construct or inspect abstract syntax tree (AST) nodes during processing.

To construct AST nodes fluently without manual node instantiations, Cascara provides generic AST helpers:

* `GenericAstMap`: Represents structured dictionary/object nodes (`{ "key": value }`).
* `GenericAstSequence`: Represents array/sequence nodes (`[ item1, item2 ]`).
* `GenericAstScalar`: Wraps primitive scalar values (`String`, `Number`, `Boolean`).

### Custom Serializer Implementation

```java
--8<-- "examples/common/PaletteJsonColorSerializer.java"
```

---

## 3. Registering Custom Serializers via SPL

Cascara uses a unified **Service Provider Layer (SPL)** to manage type descriptors and language processors. To register a custom serializer globally across all serializer instances, register it with `SPL.getRoot()` prior to performing serialization operations:

```java
SPL.getRoot().registerClass(PaletteJsonObjectColorSerializer.class);
```

When `@Priority(Priority.HIGH)` is present on your serializer class, Cascara automatically prefers your custom implementation over standard default descriptors for matching types.

---

## 4. Outbound Serialization Example

The following example registers the custom serializer and serializes an instance of `Ansi16Color.GREEN` to JSON.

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
3. **Set High Priority**: Annotate user override descriptors with `@Priority(Priority.HIGH)` so Cascara prefers them over standard primitive handlers.
4. **Leverage Service Provider Layer**: Register descriptors via `SPL.getRoot()` during application initialization to apply custom serializers framework-wide.
