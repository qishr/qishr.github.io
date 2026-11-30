public class PaletteJsonDocument {
    @SchemaID
    public static final String SCHEMA = "https://palettejson.org/schema/latest/palettejson.schema.json";
    private final String specVersion;
    private final List<PaletteEntry> palettes;

    public PaletteJsonDocument(String specVersion, List<PaletteEntry> palettes) {
        this.specVersion = specVersion;
        this.palettes = palettes;
    }

    public String getSpecVersion() {
        return specVersion;
    }

    public List<PaletteEntry> getPalettes() {
        return palettes;
    }
}