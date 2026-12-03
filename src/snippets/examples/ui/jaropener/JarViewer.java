public class JarViewer extends VBox {
    private HBox placeholder;
    private HBox mainArea;
    private CascaraTree<JarEntryNode> tree;
    private VBox infoArea;

    private final ObjectProperty<URI> uri = new SimpleObjectProperty<>(this, "uri");
    public final ObjectProperty<URI> uriProperty() {return uri;}
    public final URI getUri() {return this.uri.get();}
    public final void setUri(URI v) {this.uri.set(v);}

    public JarViewer() {
        buildView();
        uriProperty().addListener((obs,old,val) -> {
            Path path = Path.of(val);
            display(path);
        });
    }

    public void display(Path path) {
        try (JarFile jarFile = JarFile.open(path, false)) {
            JarEntryNode root = new JarEntryNode(null, null);
            List<JarEntry> entries = jarFile.getJarEntries();
            for (JarEntry jarEntry : entries) {
                String fullName = jarEntry.getName();

                String trimmedName = fullName.endsWith("/")
                    ? fullName.substring(0, fullName.length() - 1)
                    : fullName;

                String[] folderNames = trimmedName.split("/", -1);

                StringBuilder folderPath = new StringBuilder();
                JarEntryNode parentNode = root;
                for (int i = 0; i < folderNames.length - 1; i++) {
                    String folder = folderNames[i];
                    folderPath.append(folder).append("/");
                    JarEntryNode child = parentNode.getChild(folder);
                    if (child == null) {
                        child = new JarEntryNode(folder, null);
                        parentNode.getChildren().add(child);
                    }
                    parentNode = child;
                }

                JarEntryNode leafNode = root.getByPath(fullName);
                if (root.getByPath(fullName) == null) {
                    String leafName = folderNames[folderNames.length - 1];
                    JarEntryNode leaf = new JarEntryNode(leafName, jarEntry);
                    parentNode.getChildren().add(leaf);
                } else {
                    leafNode.setPayload(jarEntry);
                }
            }

            ObservableList<JarEntryNode> roots = FXCollections.observableArrayList();
            roots.addAll(root.getChildren());
            tree.setDataSource(roots);

            getChildren().setAll(mainArea);

        } catch (IOException e) {
            showErrorMessage("Error loading file: " + path, e.getMessage(), e);
        }
    }

    public void displayInfo(JarEntryNode node) {
        JarEntry jarEntry = node.getPayload();

        List<Node> children = new ArrayList<>();

        children.add(Layout.wrappedLabel("Name: " + node.getNodeName()));
        children.add(Layout.wrappedLabel("Path: " + jarEntry.getName()));

        if (!jarEntry.isDirectory()) {
            children.add(Layout.wrappedLabel("Uncompressed size: " + jarEntry.getSize()));
            children.add(Layout.wrappedLabel("Compressed size: " + jarEntry.getCompressedSize()));

            Path jarPath = Path.of(uri.get());
            try (JarFile jarFile = JarFile.open(jarPath, false)) {

                Attributes attributes = jarEntry.getAttributes();
                if (attributes != null) {
                    for (Entry<Object, Object> attrib : attributes.entrySet()) {
                        String name = attrib.getKey().toString();
                        Object value = attrib.getValue();
                        children.add(Layout.wrappedLabel(name + ": " + (value != null ? value : "")));
                    }
                }

                byte[] firstBytes;
                try (InputStream is = jarFile.getInputStream(jarEntry.getName())) {
                    firstBytes = is.readNBytes(10);
                }
                if (isAscii(firstBytes)) {
                    TextArea text = Layout.expand(new TextArea());
                    text.setText(new String(jarFile.extractFile(jarEntry.getName())));
                    children.add(text);
                } else if (isKey(jarEntry.getName())) {
                    byte[] kfBytes = jarFile.extractFile(jarEntry.getName());
                    SignatureBlock key = new SignatureBlock(new ByteArrayInputStream(kfBytes));
                    List<X509Certificate> certs = key.getCertificates();
                    for (X509Certificate cert : certs) {
                        children.add(new Separator(Orientation.HORIZONTAL));
                        X500Principal issuer = cert.getIssuerX500Principal();
                        X500Principal subject = cert.getSubjectX500Principal();
                        PublicKey publicKey = cert.getPublicKey();
                        children.add(Layout.wrappedLabel("Issuer: " + issuer.getName()));
                        children.add(Layout.wrappedLabel("Subject: " + subject.getName()));
                        children.add(Layout.wrappedLabel("Algorithm: " + cert.getSigAlgName()));
                        children.add(Layout.wrappedLabel("Expires: " + cert.getNotAfter()));
                        children.add(Layout.wrappedLabel("Public key algorithm: " + publicKey.getAlgorithm()));
                    }
                }
            } catch (IOException e) {
                showErrorMessage("Error reading JAR entry: " + jarEntry.getName(), e.getLocalizedMessage(), e);
            }
        }

        infoArea.getChildren().setAll(children);
    }

    private void buildView() {
        setPadding(new Insets(2));
        setSpacing(2);

        tree = new CascaraTree<>();
        tree.setColumnMetadata(List.of(
            new ColumnMetadata("fileName", "Name")
        ));
        tree.setOnRowClicked(this::displayInfo);
        Layout.expand(tree);

        infoArea = new VBox(8);
        Layout.expand(infoArea);

        SplitPane horizontalSplit = new SplitPane(tree, infoArea);
        horizontalSplit.setOrientation(Orientation.HORIZONTAL);
        horizontalSplit.setMinSize(0, 0);
        SplitPane.setResizableWithParent(tree, false);
        Layout.expand(horizontalSplit);

        mainArea = new HBox(horizontalSplit);
        Layout.expand(mainArea);

        placeholder = new HBox(new Label("Drop a Jar file here"));
        placeholder.setAlignment(Pos.CENTER);
        Layout.expand(placeholder);

        getChildren().setAll(placeholder);
    }

    private static boolean isAscii(byte[] bytes) {
        for (byte b : bytes) {
            if ((b & 0x80) != 0) {
                return false;
            }
        }
        return true;
    }

    private boolean isKey(String fullPath) {
        return fullPath.endsWith(".RSA") ||
               fullPath.endsWith(".DSA") ||
               fullPath.endsWith(".EC");
    }

    private void showErrorMessage(String header, String message, Throwable cause) {
        Platform.runLater(() -> {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(header);
            alert.setContentText(message);

            if (cause != null){
                // Convert the stack trace to a String
                StringWriter sw = new StringWriter();
                PrintWriter pw = new PrintWriter(sw);
                cause.printStackTrace(pw);
                String exceptionText = sw.toString();

                // Create Expandable Text Area
                Label label = new Label("The exception stacktrace was:");

                TextArea textArea = new TextArea(exceptionText);
                textArea.setEditable(false);
                textArea.setWrapText(true);
                Layout.expand(textArea);

                // Use a Grid to hold the label and the TextArea
                GridPane expContent = new GridPane();
                expContent.setMaxWidth(Double.MAX_VALUE);
                expContent.add(label, 0, 0);
                expContent.add(textArea, 0, 1);

                // Set the Expandable Content on the Alert
                alert.getDialogPane().setExpandableContent(expContent);
                alert.getDialogPane().setExpanded(false);
            }

            ThemeEngine.applyTheme(alert.getDialogPane().getScene());
            alert.getDialogPane().getStyleClass().add("dialog-pane");

            alert.showAndWait();
        });
    }
}