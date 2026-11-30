public class ColorSerialize {
    public static void main(String args[]) {
        ColorPrimitive color = Ansi16Color.GREEN;

        JsonSerializer serializer = new JsonSerializer();

        // Register the custom PaletteJSON serializer
        serializer.registerTypeDescriptor(new PaletteJsonColorSerializer());

        String json = serializer.toString(color);

        System.out.println("Serialized JSON:\n" + json);
    }
}