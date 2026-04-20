
class Stack {
    protected int arr[];
    private int top = -1;

    public Stack() {
        arr = new int[5];
    }

    public Stack(int n) {
        arr = new int[n];
    }

    public boolean isFull() {
        return top == arr.length - 1;
    }

    public boolean isEmpty() throws Exception{
        if(isEmpty()){
            throw new Exception("Stacks Underflow");
        }
        return top == -1;
    }

    public void push(int x) throws Exception {
        if (isFull()) {
            throw new Exception("Stack OverFlow");
        }
        top++;
        arr[top] = x;
    }

    public int pop() {
        int x = arr[top];
        top--;
        return x;
    }

    public int peek() {
        int x = arr[top];

        return x;
    }

    public void display() {
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public int size(){
        return top+1 ;
    }
}  