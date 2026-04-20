import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;



class Graph {
    private HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();

    public Graph(int n) {
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void addEdge(int u, int v, int cost) {
        map.get(u).put(v, cost);
        map.get(v).put(u, cost);
    }

    public void Prims() {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.cost - b.cost);
        pq.add(new Pair(3, 3, 0));
        int cost = 0;
        HashSet<Integer> set = new HashSet<>();
        while (!pq.isEmpty()) {
            Pair rv = pq.poll();
            if (set.contains(rv.u)) {
                continue;
            }
            set.add(rv.u) ; 
            System.out.println(rv);
            cost += rv.cost;
            for (int nbrs : map.get(rv.u).keySet()) {
                if (!set.contains(nbrs)) {
                    pq.add(new Pair(nbrs, rv.u, map.get(rv.u).get(nbrs)));
                }
            }
        }
        System.out.println(cost);
    }

}

class Pair {
    int u;
    int v;
    int cost;

    public Pair(int u, int v, int cost) {
        this.u = u;
        this.v = v;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return this.u + " " + this.v + " @ " + this.cost;
    }
}