public class ColorSerializeSPL {
    public static void main(String args[]) {
        // Register the custom PaletteJSON serializer
        SPL.getRoot().registerClass(PaletteJsonColorSerializer.class);

        ColorPrimitive color = Ansi16Color.GREEN;

        JsonSerializer serializer = new JsonSerializer();
        String json = serializer.toString(color);

        System.out.println("Serialized JSON:\n" + json);
    }
}