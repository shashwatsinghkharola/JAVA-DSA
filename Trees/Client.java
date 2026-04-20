public class Client {
    public static void main(String[] args) {
         BinaryTree bt = new BinaryTree() ;
         System.out.println(bt.max());
         System.out.println(bt.height());
         bt.preOrder();
         bt.postOrder();
         bt.inOrder();
    }
}
