@NoAutoRegistration
@Priority(Priority.HIGH)
public class PaletteJsonColorSerializer extends AbstractTypeDescriptor<ColorPrimitive>
        implements TypeSerializer<ColorPrimitive> {

    public PaletteJsonColorSerializer() {
        super(ColorPrimitive.class, PrimitiveType.OBJECT);
    }

    @Override
    public GenericAstMap serialize(ColorPrimitive color, Type jvmType, Serializer.Context ctx) throws SerializerException {
        if (color == null) {
            return null;
        }

        RgbaColor rgba = ColorUtils.toRgbaColor(color);

        // 1. Build components sequence [r, g, b, a] in normalized 0.0-1.0 range
        GenericAstSequence components = new GenericAstSequence()
                .add(new GenericAstScalar(rgba.getRed() / 255.0))
                .add(new GenericAstScalar(rgba.getGreen() / 255.0))
                .add(new GenericAstScalar(rgba.getBlue() / 255.0))
                .add(new GenericAstScalar(rgba.getAlpha()));

        // 2. Build HSL alt-representation
        HslaColor hsla = ColorUtils.toHslaColor(color);
        GenericAstSequence hslComponents = new GenericAstSequence()
                .add(new GenericAstScalar(hsla.getHue()))
                .add(new GenericAstScalar(hsla.getSaturation()))
                .add(new GenericAstScalar(hsla.getLightness()))
                .add(new GenericAstScalar(hsla.getAlpha()));

        GenericAstMap hslAlt = new GenericAstMap()
                .put("colorRepresentation", new GenericAstScalar("HSL"))
                .put("components", hslComponents);

        // 3. Assemble root PaletteJSON Color map
        return new GenericAstMap()
                .put("hex", new GenericAstScalar(ColorUtils.toRgbaHex(rgba)))
                .put("colorRepresentation", new GenericAstScalar("sRGB"))
                .put("components", components)
                .put("altRepresentations", new GenericAstSequence().add(hslAlt));
    }

    @Override
    public ColorPrimitive deserialize(AstNode astNode, Type jvmType, Serializer.Context ctx) throws SerializerException {
        if (astNode == null) {
            return null;
        }

        // PaletteJSON Object Node
        if (astNode instanceof MapAstNode map) {
            if (map.containsKey("hex") && map.get("hex") instanceof ScalarAstNode scalar) {
                return ColorUtils.toColor(scalar.asString());
            }

            if (map.containsKey("components") && map.get("components") instanceof SequenceAstNode seq) {
                String representation = map.containsKey("colorRepresentation")
                        ? map.getString("colorRepresentation")
                        : "sRGB";
                return parseComponents(seq, representation);
            }
        }

        // Raw Array Fallback [r, g, b, (a)]
        if (astNode instanceof SequenceAstNode seq) {
            return parseComponents(seq, "sRGB");
        }

        // Hex String Fallback ("#FF2600")
        if (astNode instanceof ScalarAstNode scalar) {
            return ColorUtils.toColor(scalar.asString());
        }

        return null;
    }

    private ColorPrimitive parseComponents(SequenceAstNode<?> seq, String representation) {
        if (seq.size() < 3) {
            return null;
        }

        double c0 = seq.getDouble(0);
        double c1 = seq.getDouble(1);
        double c2 = seq.getDouble(2);
        double alpha = seq.size() > 3 ? seq.getDouble(3) : 1.0;

        if ("HSL".equalsIgnoreCase(representation)) {
            return new HsbaColor(c0, c1, c2, alpha);
        } else {
            int r = (int) Math.round(c0 * 255.0);
            int g = (int) Math.round(c1 * 255.0);
            int b = (int) Math.round(c2 * 255.0);
            return new RgbaColor(r, g, b, alpha);
        }
    }

    @Override
    public boolean validate(String text, Reporter collector) {
        return true;
    }
}