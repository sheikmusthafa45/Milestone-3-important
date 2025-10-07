package filesystemstructureusingtheCompositePattern;

import java.util.ArrayList;
import java.util.List;

// Composite
class Directory extends FileSystemComponent {
	private List<FileSystemComponent> children;
	public Directory(String name) {
		super(name);
		children = new ArrayList<>();
	}
	
	public void addComponent(FileSystemComponent component) {
		children.add(component);
	}
	@Override
	void display(String indent) {
		System.out.println(indent + "Directory: " + name);
		for (FileSystemComponent component : children) {
			component.display(indent + " ");
		}
	}
	@Override
	long getSize() {
		return children.stream()
				.mapToLong(FileSystemComponent::getSize)
				.sum();
	}
}
