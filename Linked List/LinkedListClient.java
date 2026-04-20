public class LinkedListClient {
    public static void main(String[] args) throws Exception{
        LinkedList ll = new LinkedList() ; 
        
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addLast(50);
        ll.addLast(60);
        // ll.display();
        ll.addAtk(90, 2);
        ll.display();
        System.out.println(ll.getAtIndex(4));
        ll.removeFirst();
        ll.removeLast();
        ll.removeAtIndex(3);
        ll.display();
        // System.out.println(ll.getFirst());
        // System.out.println(ll.getLast());
    }
}
