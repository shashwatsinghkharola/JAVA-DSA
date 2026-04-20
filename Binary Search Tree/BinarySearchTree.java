public class BinarySearchTree {

    class Node {
        int val;
        Node left;
        Node right;

        Node(int x) {
            val = x;
        }
    }

    private Node root;

    BinarySearchTree(int arr[]) {
        root = createTree(arr, 0, arr.length - 1);
    }

    Node createTree(int arr[], int i, int j) {
        if (i > j) {
            return null;
        }
        int mid = (i + j) / 2;
        Node root = new Node(arr[mid]);
        root.left = createTree(arr, i, mid - 1);
        root.right = createTree(arr, mid + 1, j);

        return root;
    }

    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node root) {
        if (root == null)
            return;

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    public int max() {
        return max(root);
    }

    private int max(Node root) {
        if (root == null)
            return Integer.MIN_VALUE;

        int right = max(root.right);

        return Math.max(root.val, right);
    }

    public boolean find(int val){
         return find(root, val) ; 
    }
    private boolean find(Node root, int val) {
        if (root == null) {
            return false;
        }

        if (root.val == val)
            return true;

        if (val > root.val) {
            return find(root.right, val);
        }

        else {
            return find(root.left, val);
        }

    }
}
