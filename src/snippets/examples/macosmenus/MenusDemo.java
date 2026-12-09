public class MenusDemo extends Application {
    private static final Reporter REPORTER = Reporter.forClass(MenusDemo.class);

    private Scene scene;
    private CascaraMenus menus = null;

    public MenusDemo() {
    }

    @Override
    public void start(Stage stage) {
        try {
            registerTranslations();
        } catch (Throwable t) {
            REPORTER.error(t);
            Platform.exit();
        }

        VBox sceneRoot = new VBox();

        scene = new Scene(sceneRoot, 800, 500);
        ThemeEngine.bind(scene);
        Localization.bindDirection(scene);
        stage.setTitle(Localization.format("app.window-title"));
        stage.setScene(scene);

        // This must come after setting the scene
        menus = CascaraMenus.get(stage);
        buildFileMenu();

        stage.show();
    }

    private void buildFileMenu() {
        ObservableMenuItem fileMenu = menus.getRoot().addMenu("file", "File");

        fileMenu.addMenuItem("open-file", "Open File...")
            .setOnChoose(() -> {
                // URI uri = showOpenFileDialog(stage);
                // if (uri != null) {
                //     // openFile(uri);
                // }
            })
            .setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.META_DOWN));

        fileMenu.addSeparator();

        if (OperatingSystem.get() != OperatingSystem.MACOS) {
            fileMenu.addSeparator();
            fileMenu.addSeparator();
            fileMenu.addMenuItem("exit", "Exit")
                    .setAccelerator(new KeyCodeCombination(KeyCode.F4, KeyCombination.ALT_DOWN))
                    .setOnChoose(() -> Platform.exit());
        }
    }

    private void registerTranslations() {
        registerLanguage("en-GB");
    }

    private void registerLanguage(String languageTag) {
        InputStream translations = getClass().getResourceAsStream(languageTag + ".yaml");
        if (translations == null) {
            REPORTER.warn(MenusMessage.FAILED_READ_L10N, languageTag);
        }else {
            if (!Localization.registerTranslations(translations)) {
                System.exit(0);
            }
        }
    }
}
