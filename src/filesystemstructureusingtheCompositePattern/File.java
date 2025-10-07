package filesystemstructureusingtheCompositePattern;

// Leaf
class File extends FileSystemComponent {
	private long size;
	public File(String name, long size) {
		super(name);
		this.size = size;
	}
	@Override
	void display(String indent) {
		System.out.println(indent + "File: " + name + " (" + size + " bytes)");
	}
	@Override
	long getSize() {
		return size;
	}
}