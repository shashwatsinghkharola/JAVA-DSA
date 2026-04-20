public class LinkedList {
     
    class Node{
        int val ; 
        Node next ; 

       public Node(int val){
           this.val = val ;
       }
    }
    private Node head ; 
    private int size ; 
    private Node tail ; 

    public void addFirst(int x){
        Node nn = new Node(x);
        if(size==0){
            head = nn ; 
            tail = nn  ; 
        }
        else{
            nn.next = head ; 
            head = nn ; 
        }
        size++ ;
    }

    public void addAtk(int x , int k)throws Exception{
          
        if(k==0){
            addFirst(x);
        }
        else if(k==size){
           addLast(x);
        }
        else{
            Node nn = new Node(x) ; 
            Node k_Nth = getNode(k-1);
            nn.next = k_Nth.next ; 
            k_Nth.next = nn ;
            size++ ; 
        }
    }

    private Node getNode(int k) throws Exception{
        if(k<0 || k>size)throw new Exception("K is out of range");
        Node temp = head ; 
        for(int i = 0 ; i<k ; i++){
            temp = temp.next ; 
        }

        return temp ;
    }

    public void addLast(int x){
        if(size==0){
           addFirst(x);
        }
        else{
            Node nn = new Node(x);
            tail.next = nn ; 
            tail = nn ; 
            size++ ;
        }
        
    }

    public int getFirst(){
        return head.val;
    } 

    public int getLast(){
        return tail.val;
    } 

    public int getAtIndex(int K) throws Exception{
        return getNode(K).val ;
    } 

    public int removeFirst(){
         Node temp = head ; 
         head = head.next ; 
         size-- ; 
         return temp.val ; 
    }
    public int removeLast() throws Exception{
        Node prev = getNode(size-2);
        Node temp = tail ; 
        tail = prev ; 
        tail.next = null ; 
        size-- ; 

        return temp.val ;

    }
    public int removeAtIndex(int k) throws Exception{
         if(k==0){
            removeFirst() ; 
         }
         else if(k==size){
             removeLast();
         }
         else{
             Node prev = getNode(k-1);
             Node curr = prev.next ; 
             prev.next = curr.next ; 
             curr.next = null ; 
             size-- ; 
         }
       return getNode(k).val ;  
    }
    public void display(){
        Node temp = head ; 
        while(temp != null){
            System.out.print(temp.val + "->" );
            temp = temp.next ; 
        }
        System.out.print("null");
        System.out.println();
    }
}  