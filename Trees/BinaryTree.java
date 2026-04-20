import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {

    public class Node {
        int val;
        Node left;
        Node right;

        Node(int d) {
            val = d;
        }
    }

    private Node root;
    Scanner sc = new Scanner(System.in);

    public BinaryTree() {
        root = createBinaryTree();
    }

    private Node createBinaryTree() {

        int d = sc.nextInt();
        Node nn = new Node(d);
        boolean hlc = sc.nextBoolean();
        if (hlc) {
            nn.left = createBinaryTree();
        }
        boolean hrc = sc.nextBoolean();
        if (hrc) {
            nn.right = createBinaryTree();
        }

        return nn;
    }

    public void display() {
        display(root);
    }

    private void display(Node root) {
        if (root == null) {
            return;
        }
        String s = "<--" + root.val + "-->";

        if (root.left != null) {
            s = root.left.val + s;
        } else {
            s = "." + s;
        }
        if (root.right != null) {
            s = s + root.right.val;
        } else {
            s = s + ".";
        }

        System.out.println(s);
        display(root.left);
        display(root.right);
    }

    public boolean find() {
        return find(root, 0);
    }

    private boolean find(Node root, int v) {
        if (root == null)
            return false;

        if (root.val == v)
            return true;

        return find(root.left, v) || find(root.right, v);
    }

    public int max() {
        return max(root);
    }

    private int max(Node root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int left = max(root.left);
        int right = max(root.right);

        return Math.max(left, Math.max(root.val, right));
    }

    public int height() {
        return height(root);
    }

    private int height(Node root) {
        if (root == null)
            return -1;

        int left = height(root.left);
        int right = height(root.right);

        return Math.max(left, right) + 1;
    }

    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(Node root) {
        if (root == null)
            return;

        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(Node root) {
        if (root == null)
            return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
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

    private Node createTreeFromLevelOrder() {
        Queue<Node> q = new LinkedList<>();
        int num = sc.nextInt();
        Node root = new Node(num);
        q.add(root);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            int c1 = sc.nextInt();
            int c2 = sc.nextInt();
            if (c1 != -1) {
                Node n = new Node(c1);
                curr.left = n;
                q.add(n);
            }
            if (c2 != -1) {
                Node n = new Node(c2);
                curr.right = n;
                q.add(n);
            }
        }

    }

}