public class ColorDeserialize {
    public static void main(String[] args) {
        // Register the custom PaletteJSON serializer
        SPL.getRoot().registerClass(PaletteJsonColorSerializer.class);

        String json = """
            {
              "hex": "#1BC702",
              "colorRepresentation": "sRGB",
              "components": [
                0.105882,
                0.780392,
                0.007843,
                1.0
              ],
              "altRepresentations": [
                {
                  "colorRepresentation": "HSL",
                  "components": [112.38, 0.98, 0.78, 1.0]
                }
              ]
            }
            """;

        JsonSerializer serializer = new JsonSerializer();
        ColorPrimitive color = serializer.fromString(json, ColorPrimitive.class);

        System.out.println("Deserialized ColorPrimitive: " + color);
        if (color instanceof RgbaColor rgba) {
            System.out.printf("sRGB Channels -> R: %d, G: %d, B: %d, Alpha: %.2f%n",
                rgba.getRed(), rgba.getGreen(), rgba.getBlue(), rgba.getAlpha());
        }
    }
}