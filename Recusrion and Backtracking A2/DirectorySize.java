import java.util.*;

class FileNode {
    String name;
    int size; 
    boolean isFile;
    List<FileNode> children;

    FileNode(String name, int size) {
        this.name = name;
        this.size = size;
        this.isFile = true;
        this.children = new ArrayList<>();
    }

    FileNode(String name) {
        this.name = name;
        this.isFile = false;
        this.children = new ArrayList<>();
    }

    void addChild(FileNode node) {
        children.add(node);
    }
}

public class DirectorySize {

    public static int calculateSize(FileNode node) {

        if (node.isFile) {
            System.out.println("File: " + node.name + " Size: " + node.size);
            return node.size;
        }
        int total = 0;
        System.out.println("Entering Directory: " + node.name);

        for (FileNode child : node.children) {
            total += calculateSize(child);
        }

        System.out.println("Leaving Directory: " + node.name + " Total: " + total);
        return total;
    }

    public static void main(String[] args) {

        FileNode project = new FileNode("project");

        FileNode src = new FileNode("src");
        src.addChild(new FileNode("main.java", 100));
        src.addChild(new FileNode("utils.java", 50));

        FileNode docs = new FileNode("docs");
        docs.addChild(new FileNode("readme.txt", 10));

        FileNode guides = new FileNode("guides");
        guides.addChild(new FileNode("setup.pdf", 200));

        docs.addChild(guides);

        project.addChild(src);
        project.addChild(docs);
        project.addChild(new FileNode("config.xml", 20));

        int totalSize = calculateSize(project);
        System.out.println("Total Directory Size: " + totalSize + " KB");
    }
}
