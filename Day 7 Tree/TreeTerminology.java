class TreeNode {
    String data;
    TreeNode left, right;

    TreeNode(String data) {
        this.data = data;
        left = right = null;
    }
}

public class TreeTerminology {
    public static void main(String[] args) {

        // Creating tree
        TreeNode root = new TreeNode("CEO");
        root.left = new TreeNode("CTO");
        root.right = new TreeNode("CFO");

        root.left.left = new TreeNode("Dev Lead");
        root.left.right = new TreeNode("HR");

        root.left.left.left = new TreeNode("Dev1");
        root.left.left.right = new TreeNode("Dev2");

        // Leaf Nodes
        System.out.println("Leaf Nodes:");
        printLeafNodes(root);

        // Height
        System.out.println("Height: " + height(root));

        // Depth of Dev Lead
        System.out.println("Depth of Dev Lead: " + depth(root, "Dev Lead", 0));

        // Ancestors of Dev1
        System.out.print("Ancestors of Dev1: ");
        printAncestors(root, "Dev1");

        // Degree of CTO
        System.out.println("\nDegree of CTO: " + degree(root.left));
    }

    static void printLeafNodes(TreeNode root) {
        if (root == null) return;
        if (root.left == null && root.right == null)
            System.out.println(root.data);
        printLeafNodes(root.left);
        printLeafNodes(root.right);
    }

    static int height(TreeNode root) {
        if (root == null) return -1;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static int depth(TreeNode root, String key, int d) {
        if (root == null) return -1;
        if (root.data.equals(key)) return d;

        int left = depth(root.left, key, d + 1);
        if (left != -1) return left;

        return depth(root.right, key, d + 1);
    }

    static boolean printAncestors(TreeNode root, String key) {
        if (root == null) return false;

        if (root.data.equals(key)) return true;

        if (printAncestors(root.left, key) || printAncestors(root.right, key)) {
            System.out.print(root.data + " ");
            return true;
        }
        return false;
    }

    static int degree(TreeNode node) {
        int count = 0;
        if (node.left != null) count++;
        if (node.right != null) count++;
        return count;
    }
}