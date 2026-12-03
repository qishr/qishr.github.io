public class JarOpener extends Application {
    private static final Reporter REPORTER = Reporter.forClass(JarOpener.class);

    private Scene scene;
    private CascaraMenus menus = null;
    private MacosMovedFileListener listener;
    private Label jarPathLabel;
    private JarViewer jarViewer;

    public JarOpener() {}

    @Override
    public void start(Stage stage) {
        registerTranslations();

        VBox sceneRoot = new VBox();

        VBox layout = new VBox();
        layout.setSpacing(0);
        layout.setPadding(new Insets(0));
        layout.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        VBox.setVgrow(layout, Priority.ALWAYS);
        HBox.setHgrow(layout, Priority.ALWAYS);

        jarPathLabel = new Label();
        jarPathLabel.setPadding(new Insets(8));

        jarViewer = new JarViewer();
        jarViewer.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        VBox.setVgrow(jarViewer, Priority.ALWAYS);
        HBox.setHgrow(jarViewer, Priority.ALWAYS);

        layout.getChildren().addAll(jarPathLabel, jarViewer);
        sceneRoot.getChildren().add(layout);

        scene = new Scene(sceneRoot, 800, 500);
        ThemeEngine.bind(scene);
        Localization.bindDirection(scene);
        stage.setTitle(Localization.format("app.window-title"));
        stage.setScene(scene);

        // This must come after setting the scene
        menus = CascaraMenus.get(stage, Localization.format("app.window-title"));
        buildFileMenu(stage);

        scene.setOnDragOver(event -> {
            Dragboard db = event.getDragboard();
            if (db.hasFiles() && hasJarFile(db.getFiles())) {
                event.acceptTransferModes(TransferMode.COPY);
            }
            event.consume();
        });

        scene.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean opened = false;
            if (db.hasFiles()) {
                for (File file : db.getFiles()) {
                    if (file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".jar")) {
                        openJar(file.toURI(), stage);
                        opened = true;
                        break;
                    }
                }
            }
            event.setDropCompleted(opened);
            event.consume();
        });

        stage.show();
    }

    private void openJar(URI uri, Stage stage) {
        if (listener != null) {
            listener.close();
            listener = null;
        }
        try {
            Path path = Path.of(uri);
            stage.setTitle(path.getFileName().toString());
            listener = new MacosMovedFileListener();
            listener.setHandler(newPath ->
                Platform.runLater(() -> openJar(newPath.toUri(), stage))
            );
            listener.watch(path);
        } catch (Exception ignored) {
            stage.setTitle(Localization.format("app.window-title"));
        }
        jarPathLabel.setText(uri.toString());
        jarViewer.setUri(uri);
    }

    private static boolean hasJarFile(List<File> files) {
        if (files == null || files.isEmpty()) {
            return false;
        }
        return files.stream().anyMatch(JarOpener::isJarFile);
    }

    private static boolean isJarFile(File file) {
        return file != null
                && file.isFile()
                && file.getName().toLowerCase(Locale.ROOT).endsWith(".jar");
    }

    public static boolean isMacosRuntime() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }

    private void buildFileMenu(Stage stage) {
        ObservableMenuItem fileMenu = menus.getRoot().addMenu("file", "File");

        fileMenu.addMenuItem("open-file", "Open File...")
            .setOnChoose(() -> {
                URI uri = showOpenFileDialog(stage);
                if (uri != null) {
                    openJar(uri, stage);
                }
            })
            .setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.META_DOWN));

        fileMenu.addSeparator();

        if (!isMacosRuntime()) {
            fileMenu.addSeparator();
            fileMenu.addSeparator();
            fileMenu.addMenuItem("exit", "Exit")
                    .setAccelerator(new KeyCodeCombination(KeyCode.F4, KeyCombination.ALT_DOWN))
                    .setOnChoose(() -> Platform.exit());
        }
    }

    public URI showOpenFileDialog(Stage stage) {
        String title = Localization.format("title.open-jar-file");
        List<ExtensionFilter> fxFilters = new ArrayList<>();
        fxFilters.add(new ExtensionFilter(Localization.format("title.jar-files"), "*.jar"));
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
            REPORTER.warn(JarOpenerMessage.FAILED_READ_L10N, languageTag);
        }else {
            if (!Localization.registerTranslations(translations)) {
                System.exit(0);
            }
        }
    }
}
