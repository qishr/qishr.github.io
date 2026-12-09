public class MacosFilesDemo extends Application {
    static {
        MacosOpenFileListener.setHandler(uri -> {
            MacosFilesDemo.onOpenUri(uri);
        });
    }

    private static final Reporter REPORTER = Reporter.forClass(MacosFilesDemo.class);
    private static MacosFilesDemo instance;

    private Stage stage;
    private Scene scene;
    private CascaraMenus menus = null;
    private MacosMovedFileListener listener;
    private Label pathLabel;

    public MacosFilesDemo() {
        instance = this;
    }

    public static void onOpenUri(URI uri) {
        if (instance != null) {
            instance.openFile(uri);
        }
    }

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        try {
            registerTranslations();
        } catch (Throwable t) {
            REPORTER.error(t);
            Platform.exit();
        }

        VBox sceneRoot = new VBox();

        pathLabel = new Label();
        pathLabel.setPadding(new Insets(8));

        sceneRoot.getChildren().add(pathLabel);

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

    private void openFile(URI uri) {
        if (listener != null) {
            listener.close();
            listener = null;
        }
        try {
            Path path = Path.of(uri);
            stage.setTitle(path.getFileName().toString());
            listener = new MacosMovedFileListener();
            listener.setHandler(newPath ->
                Platform.runLater(() -> openFile(newPath.toUri()))
            );
            listener.watch(path);
        } catch (Exception ignored) {
            stage.setTitle(Localization.format("app.window-title"));
        }
        pathLabel.setText(uri.toString());
    }

    private void buildFileMenu() {
        ObservableMenuItem fileMenu = menus.getRoot().addMenu("file", "File");

        fileMenu.addMenuItem("open-file", "Open File...")
            .setOnChoose(() -> {
                URI uri = showOpenFileDialog(stage);
                if (uri != null) {
                    openFile(uri);
                }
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

    public URI showOpenFileDialog(Stage stage) {
        String title = Localization.format("title.open-file");
        List<ExtensionFilter> fxFilters = new ArrayList<>();
        fxFilters.add(new ExtensionFilter(Localization.format("title.all-files"), "*.*"));
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);
        fileChooser.getExtensionFilters().addAll(fxFilters);
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            return file.toURI();
        }
        return null;
    }

    private void registerTranslations() {
        registerLanguage("en-GB");
    }

    private void registerLanguage(String languageTag) {
        InputStream translations = getClass().getResourceAsStream(languageTag + ".yaml");
        if (translations == null) {
            REPORTER.warn(MacosFilesMessage.FAILED_READ_L10N, languageTag);
        }else {
            if (!Localization.registerTranslations(translations)) {
                System.exit(0);
            }
        }
    }
}
