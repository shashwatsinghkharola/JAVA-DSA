public class Client {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90 };
        BinarySearchTree bst = new BinarySearchTree(arr);
        bst.inOrder();

        System.out.println(bst.max());
        System.out.println(bst.find(70));
    }
}
