import java.util.Scanner;
class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}
public class BinaryTree {
    static Scanner sc = new Scanner(System.in);
    static TreeNode create() {
        int value = sc.nextInt();
        if (value == -1)
            return null;
        TreeNode node = new TreeNode(value);
        node.left = create();
        node.right = create();

        return node;
    }
    static void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }
    static void preorder(TreeNode root) {
        if (root == null) return;

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    static void postorder(TreeNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
    static int countNodes(TreeNode root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
    public static void main(String[] args) {
        System.out.println("Enter tree in preorder (-1 for null):");
        TreeNode root = create();
        System.out.print("Inorder: ");
        inorder(root);
        System.out.print("\nPreorder: ");
        preorder(root);
        System.out.print("\nPostorder: ");
        postorder(root);
        System.out.println("\nTotal nodes: " + countNodes(root));
        sc.close();
    }
}