import java.util.ArrayList;

public class Heaps <T extends Comparable<T>> {
    ArrayList<T> ll = new ArrayList<>();

    public void add(T x) {
        ll.add(x);
        upHeap(ll.size() - 1);
    }

    private void upHeap(int ci) {
        int pi = (ci - 1) / 2;

        if (isLarger(ll.get(ci) , ll.get(pi) )>0) {
            swap(ci, pi);
            upHeap(pi);
        }

    }

    private void swap(int i, int j) {
        T ith = ll.get(i);
        T jth = ll.get(j);

        ll.set(i, jth);
        ll.set(j, ith);
    }

    public int size() {
        return ll.size();
    }

    public T getmin() {
        return ll.get(0);
    }

    public T remove() {
        int last = ll.size() - 1;
        swap(last , 0  );
        T rmv = ll.remove(ll.size() - 1);

        downHeap(0);

        return rmv;
    }

    private void downHeap(int pi) {
        int lci = 2 * pi + 1;
        int rci = 2 * pi + 2;

        int min = pi;
        if (lci < ll.size() && isLarger(ll.get(lci), ll.get(min))<0) {
            min = lci;
        }
        if (rci < ll.size() && isLarger(ll.get(rci), ll.get(min))<0) {
            min = rci;
        }

        if (min != pi) {
            swap(pi, min);
            downHeap(min);
        }

    }

    private int isLarger(T o1 , T o2){
        return o1.compareTo(o2);
    }

    public void display() {
        System.out.println(ll);
    }
}
