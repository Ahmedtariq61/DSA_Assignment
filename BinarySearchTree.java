public class BinarySearchTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    Node root;

    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, int data) {
        if (node == null) return new Node(data);
        if (data < node.data) node.left = insertRec(node.left, data);
        else if (data > node.data) node.right = insertRec(node.right, data);
        return node;
    }

    public void inorder() {
        System.out.print("Inorder: ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.data + " ");
            inorderRec(node.right);
        }
    }

    public void preorder() {
        System.out.print("Preorder: ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorderRec(node.left);
            preorderRec(node.right);
        }
    }

    public void postorder() {
        System.out.print("Postorder: ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node != null) {
            postorderRec(node.left);
            postorderRec(node.right);
            System.out.print(node.data + " ");
        }
    }

    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node node, int key) {
        if (node == null) return false;
        if (node.data == key) return true;
        if (key < node.data) return searchRec(node.left, key);
        return searchRec(node.right, key);
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private Node deleteRec(Node node, int key) {
        if (node == null) return null;
        if (key < node.data) node.left = deleteRec(node.left, key);
        else if (key > node.data) node.right = deleteRec(node.right, key);
        else {
            if (node.left == null) return node.right;
            else if (node.right == null) return node.left;
            node.data = minValue(node.right);
            node.right = deleteRec(node.right, node.data);
        }
        return node;
    }

    private int minValue(Node node) {
        int min = node.data;
        while (node.left != null) {
            node = node.left;
            min = node.data;
        }
        return min;
    }

    private int maxValue(Node node) {
        int max = node.data;
        while (node.right != null) {
            node = node.right;
            max = node.data;
        }
        return max;
    }

    public int totalNodes() {
        return countNodes(root);
    }

    private int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int leafNodes() {
        return countLeafNodes(root);
    }

    private int countLeafNodes(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeafNodes(node.left) + countLeafNodes(node.right);
    }

    public int height() {
        return treeHeight(root);
    }

    private int treeHeight(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(treeHeight(node.left), treeHeight(node.right));
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        int[] elements = {50, 30, 70, 20, 40, 60, 80};
        for (int e : elements) bst.insert(e);

        bst.inorder();
        bst.preorder();
        bst.postorder();

        System.out.println("Search 60: " + bst.search(60));

        bst.delete(80);
        System.out.print("After deleting 80, inorder: ");
        bst.inorder();

        System.out.println("Min: " + bst.minValue(bst.root));
        System.out.println("Max: " + bst.maxValue(bst.root));
        System.out.println("Total nodes: " + bst.totalNodes());
        System.out.println("Leaf nodes: " + bst.leafNodes());
        System.out.println("Tree height: " + bst.height());
    }
}
