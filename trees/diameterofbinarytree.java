import java.util.Scanner;

public class diameterofbinarytree {
    public static class node {
        int val;
        node left;
        node right;

        public node(int val) {
            this.val = val;
        }
    }

    // Height is measured in edges: an empty tree has height -1 and a leaf has height 0.
    public static int height(node root) {
        if (root == null) {
            return -1;
        }
        return 1 + Math.max(height(root.left), height(root.right));
    }

    /**
     * Returns the tree diameter measured in edges.
     * The post-order traversal computes height and updates the best diameter in O(n).
     */
    private static int heightAndUpdateDiameter(node root, int[] bestDiameter) {
        if (root == null) {
            return -1;
        }

        int leftHeight = heightAndUpdateDiameter(root.left, bestDiameter);
        int rightHeight = heightAndUpdateDiameter(root.right, bestDiameter);
        bestDiameter[0] = Math.max(bestDiameter[0], leftHeight + rightHeight + 2);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static int diameter(node root) {
        if (root == null) {
            return 0;
        }
        int[] bestDiameter = {0};
        heightAndUpdateDiameter(root, bestDiameter);
        return bestDiameter[0];
    }

    public static void main(String[] args) {
        node root = new node(1);
        node a = new node(2);
        node b = new node(3);
        root.left = a;
        root.right = b;

        node c = new node(4);
        node d = new node(5);
        a.left = c;
        a.right = d;

        node e = new node(6);
        b.right = e;

        System.out.print(diameter(root));
    }
}
