import java.util.ArrayList;

public class Heap {
    ArrayList<Integer> ll = new ArrayList<>();

    public void add(int x) {
        ll.add(x);
        upHeap(ll.size() - 1);
    }

    private void upHeap(int ci) {
        int pi = (ci - 1) / 2;

        if (ll.get(ci) < ll.get(pi)) {
            swap(ci, pi);
            upHeap(pi);
        }

    }

    private void swap(int i, int j) {
        int ith = ll.get(i);
        int jth = ll.get(j);

        ll.set(i, jth);
        ll.set(j, ith);
    }

    public int size() {
        return ll.size();
    }

    public int getmin() {
        return ll.get(0);
    }

    public int remove() {
        int last = ll.size() - 1;
        swap(last , 0  );
        int rmv = ll.remove(ll.size() - 1);

        downHeap(0);

        return rmv;
    }

    private void downHeap(int pi) {
        int lci = 2 * pi + 1;
        int rci = 2 * pi + 2;

        int min = pi;
        if (lci < ll.size() && ll.get(lci) < ll.get(min)) {
            min = lci;
        }
        if (rci < ll.size() && ll.get(rci) < ll.get(min)) {
            min = rci;
        }

        if (min != pi) {
            swap(pi, min);
            downHeap(min);
        }

    }

    public void display() {
        System.out.println(ll);
    }
}
