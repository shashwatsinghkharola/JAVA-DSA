public class HashMap {
    class Node {
        String key;
        Integer value;
        Node next;

        public Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node bucket[];
    private int size;

    public HashMap(int n) {
        bucket = new Node[n];
    }

    public HashMap() {
        this(4);
    }

    public void put(String key, int value) {
        int bn = hashFunc(key);
        Node temp = bucket[bn];
        while (temp != null) {
            if (temp.key.equals(key)) {
                temp.value = value;
                return ; 
            }
            temp = temp.next;
        }

        Node nn = new Node(key, value);
        nn.next = bucket[bn];
        bucket[bn] = nn;

        size++;
    }

    public Integer get(String key) {
        int bn = hashFunc(key);
        Node temp = bucket[bn];
        while (temp != null) {
            if (temp.key.equals(key)) {
                return temp.value;
            }
            temp = temp.next;
        }

        double tf = 2.0;
        double lf = (1.0) / bucket.length;
        if (tf < lf) {
            rehashing();
        }

        return null;

    }

    public void rehashing() {
        Node newBucket[] = new Node[2 * bucket.length];
        Node a[] = bucket;
        size = 0;
        for (Node temp : a) {
            while (temp != null) {
                put(temp.key, temp.value);
                temp = temp.next;
            }
        }
    }

    @Override
    public String toString(){
        String s = "{" ; 
        for(Node temp : bucket){
            while(temp != null){
                s = s + temp.key +"="+temp.value + " , " ; 
                temp = temp.next ; 
            }
        }

        return s+"}" ; 
    }

    public Integer remove(String key) {
        int bn = hashFunc(key);
        Node curr = bucket[bn];
        Node prev = null;
        while (curr != null) {
            if (curr.key.equals(key)) {
                break;
            }
            prev = curr;
            curr = curr.next;
        }

        if (curr == null)
            return null;

        if (prev == null) {
            bucket[bn] = curr.next;
            curr.next = null;
        } else {
            prev.next = curr.next;
            curr.next = null;
        }

        return curr.value;
    }

    private int hashFunc(String key) {
        int idx = key.hashCode() % bucket.length;

        if (idx < 0) {
            idx += bucket.length;
        }

        return idx;
    }
}
