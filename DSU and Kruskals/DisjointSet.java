import java.util.HashMap;

public class DisjointSet {
    class Node {
        int val;
        int rank;
        Node parent;
    }

    private HashMap<Integer, Node> map = new HashMap<>();

    // public DisjointSet(int n) {
    //     for (int i = 1; i <= n; i++) {
    //         createSet(i);
    //     }
    // }

    public void createSet(int val) {
        Node nn = new Node();
        nn.val = val;
        nn.rank = 0;
        nn.parent = nn;
        map.put(val, nn);
    }

    public int find(int v) {
        Node nn = map.get(v);
        return find(nn).val;
    }

    private Node find(Node n) {
        if (n == n.parent) {
            return n;
        }

        return n.parent = find(n.parent);
    }

    public void union(int v, int u) {
        Node pv = find(map.get(v));
        Node pu = find(map.get(u));

        if (pv.rank == pu.rank) {
            pv.parent = pu;
            pu.rank++;
        } else if (pu.rank > pv.rank) {
            pv.parent = pu;
        } else {
            pu.parent = pv;
        }
    }
}
