// recursive

boolean search(Node root, int x) {
    if (root == null)
        return false;
    if (root.data == x)
        return true;
    return x < root.data ? search(root.left, x) : search(root.right, x);
}
    


//iterative 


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
