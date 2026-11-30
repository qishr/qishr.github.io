public class ValidatePaletteJson {
    public static void main(String args[]) throws IOException {
        try {

            JsonSerializer serializer = new JsonSerializer();

            // Register the custom PaletteJSON serializer
            serializer.registerTypeDescriptor(new PaletteJsonColorSerializer());

            PaletteEntry palette = new PaletteEntry(
                "ANSI Sample",
                "ansi-sample",
                "categorical",
                "sRGB",
                List.of(Ansi16Color.GREEN, Ansi16Color.RED));

            PaletteJsonDocument document = new PaletteJsonDocument(
                    "0.1",
                    List.of(palette));

            // Serialize it and show the JSON
            String json = serializer.toString(document);
            System.out.println("Serialized JSON:\n" + json);

            JsonNode validData = new JsonAstParser().parse(json);

            new SchemaValidator().validate(validData);

        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
        }
    }
}