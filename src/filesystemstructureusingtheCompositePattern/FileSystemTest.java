package filesystemstructureusingtheCompositePattern;

//Test
public class FileSystemTest {
	public static void main(String[] args) {
		Directory root = new Directory("root");
		Directory documents = new Directory("documents");
		File file1 = new File("doc1.txt", 1000);
		File file2 = new File("doc2.txt", 2000);
		documents.addComponent(file1);
		documents.addComponent(file2);
		root.addComponent(documents);
		root.display("");
		System.out.println("Total size: " + root.getSize() + " bytes");
	}
}