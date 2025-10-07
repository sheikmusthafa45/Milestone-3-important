package filesystemstructureusingtheCompositePattern;

abstract class FileSystemComponent {
	 protected String name;
	 public FileSystemComponent(String name) {
	 this.name = name;
	 }
	 abstract void display(String indent);
	 abstract long getSize();
	}