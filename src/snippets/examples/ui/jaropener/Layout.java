public final class Layout {

    private Layout() {
    }

    public static <T extends Region> T expand(T region) {
        region.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        VBox.setVgrow(region, Priority.ALWAYS);
        HBox.setHgrow(region, Priority.ALWAYS);
        return region;
    }

    public static Label wrappedLabel(String text) {
        Label label = new Label(text);
        label.setWrapText(true);
        return label;
    }
}