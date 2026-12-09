public class Main {
    public static void main(String[] args) {
        try (InputStream is = JreUtils.getResourceAsStream(Main.class, "app.properties")) {
            // This must be called before any other class that references `Cascara`
            Cascara.initializeProperties(is);
        } catch (Exception e) {
            System.err.println("Failed to initialize with app.properties: " + e.getLocalizedMessage());
            System.exit(1);
        }
        Application.launch(MacosFilesDemo.class, args);
    }
}