public class PaletteEntry {
    private final String name;
    private final String slug;
    private final String type;
    private final String colorRepresentation;
    private final List<ColorPrimitive> colors;

    public PaletteEntry(
            String name,
            String slug,
            String type,
            String colorRepresentation,
            List<ColorPrimitive> colors) {
        this.name = name;
        this.slug = slug;
        this.type = type;
        this.colorRepresentation = colorRepresentation;
        this.colors = colors;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getType() {
        return type;
    }

    public String getColorRepresentation() {
        return colorRepresentation;
    }

    public List<ColorPrimitive> getColors() {
        return colors;
    }
}