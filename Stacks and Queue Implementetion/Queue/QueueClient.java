
public class QueueClient {
    public static void main(String[] args) throws Exception {
        // Queue q = new Queue();
        // q.enqueue(10);
        // q.enqueue(20);
        // q.enqueue(30);
        // q.enqueue(40);
        // q.enqueue(50);
        // q.display();
        // q.reverse(q);
        // q.display();
        DynamicQueue q = new DynamicQueue();
        q.enqueue(12);
        q.enqueue(15);
        q.enqueue(17);
        q.enqueue(19);
        q.enqueue(14);
        q.enqueue(45);
        q.enqueue(20);
        q.display();
       
    }
}

class Queue {
    protected int arr[];
    protected int front = 0;
    protected int size =  0 ;

    public Queue() {
        arr = new int[5];
    }

    public Queue(int n) {
        arr = new int[n];
    }

    public void enqueue(int x) throws Exception {
        if(isFull()){
          throw new Exception();
        }
        int idx = (front+size)%arr.length;
        arr[idx] = x;
        size++;

    }

    public int dequeue() throws Exception {
        if(isEmpty()){
            throw new Exception("Queue is Empty");
        }
        int x = arr[front];
        front=(front+1)%arr.length;
        size--;
        return x;
    }

    public int getFront(){
        int x = arr[front];
        return x ;
    }

    public boolean isEmpty() {
       return size==0 ;
    }

    public boolean isFull() {
        return size==arr.length;
    }

    public void display() {
        for(int i = 0 ; i<size ; i++){
            System.out.print(arr[(front+i)%arr.length]+" ");
        }
         System.out.println();
    }

    public int size(){
         return size;
    }

    public void reverse(Queue q)throws Exception{
        if(q.isEmpty()){
            return;
        }
        int val = q.dequeue();
        reverse(q);
        q.enqueue(val);
    }
}