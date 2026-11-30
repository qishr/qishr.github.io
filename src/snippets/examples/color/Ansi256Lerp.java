public class Ansi256Lerp {
    public static void main(String[] args) {
        Ansi256Color left = Ansi256Color.HONEYDEW_2;
        Ansi256Color right = Ansi256Color.PLUM_3;

        TextualTable table = new TextualTable()
            .addColumn("RGBa Color")
            .addColumn("ANSI 256 Color")
            .setAnsiEscapeHandling(EscapeHandling.INTERPRET)
            .setStyle(TextualTable.Style.ROUNDED)
            .setBorderColor(Ansi256Color.AQUA);

        for (int i = 0; i < 10; i++) {
            ColorPrimitive color = ColorUtils.lerp(left, right, 0.1 * i);
            Ansi256Color nearest = Ansi256Color.nearest(color);
            table.addRow(
                ColorUtils.toAnsiString(color),
                ColorUtils.toAnsiString(nearest)
            );
        }

        try {
            table.render(System.out);
        } catch (IOException ignored) {}
    }
}