@SchemaDefinition
public class JarEntryNode extends ObservableTreeNode<JarEntryNode,JarEntry> {
    @SchemaProperty
    private String fileName;

    public JarEntryNode(String fileName, JarEntry entry) {
        super(null, fileName);
        set("fileName", fileName);
        setPayload(entry);
    }

	@Override
	protected JarEntryNode self() {
        return this;
	}
}