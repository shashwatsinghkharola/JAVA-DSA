public class DynamicQueue extends Queue {
    
    @Override
    public void enqueue(int x)throws Exception{
        if(isFull()){
            int newArr[] = new int[2*arr.length];
            for(int i = 0 ; i<size ; i++){
                 newArr[i] = arr[(front+i)%arr.length];
            }

            arr = newArr;
            front = 0 ;
        }
        super.enqueue(x);
    }
}
