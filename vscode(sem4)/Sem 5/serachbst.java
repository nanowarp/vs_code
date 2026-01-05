class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BST {
    Node root;

    Node insert(Node root, int x) {
        if (root == null)
            return new Node(x);
        if (x < root.data)
            root.left = insert(root.left, x);
        else if (x > root.data)
            root.right = insert(root.right, x);
        return root;
    }

    boolean search(Node root, int x) {
        while (root != null) {
            if (root.data == x)
                return true;
            else if (x < root.data)
                root = root.left;
            else
                root = root.right;
        }
        return false;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    Node delete(Node root, int key) {
        if (root == null)
            return root;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            root.data = minValue(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    int minValue(Node root) {
        int min = root.data;
        while (root.left != null) {
            min = root.left.data;
            root = root.left;
        }
        return min;
    }

    public static void main(String[] args) {
        BST tree = new BST();
        tree.root = tree.insert(tree.root, 50);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 70);
        tree.insert(tree.root, 20);
        tree.insert(tree.root, 40);
        tree.insert(tree.root, 60);
        tree.insert(tree.root, 80);

        System.out.print("Inorder Traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        int x = 60;
        if (tree.search(tree.root, x))
            System.out.println(x + " found in BST");
        else
            System.out.println(x + " not found in BST");

        System.out.println("Deleting 20...");
        tree.root = tree.delete(tree.root, 20);
        System.out.print("Inorder after deletion: ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.println("Deleting 30...");
        tree.root = tree.delete(tree.root, 30);
        System.out.print("Inorder after deletion: ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.println("Deleting 50...");
        tree.root = tree.delete(tree.root, 50);
        System.out.print("Inorder after deletion: ");
        tree.inorder(tree.root);
        System.out.println();
    }
}
