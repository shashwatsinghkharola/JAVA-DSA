import java.util.*;

public class Dijikstart {

    private HashMap<Integer, HashMap<Integer, Integer>> map;

    public Dijikstart(int n) {
        map = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void AddEdge(int v1, int v2, int cost) {
        map.get(v1).put(v2, cost);
        map.get(v2).put(v1, cost);
    }

    public void minCost(int src) {
        HashSet<Integer> set = new HashSet<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.cost - b.cost);
        pq.add(new Pair(src, "" + src, 0));
        while (!pq.isEmpty()) {
            Pair rv = pq.poll();
            if (set.contains(rv.node)) {
                continue;
            }
            set.add(rv.node) ; 
            System.out.println(rv);
            for (int nbrs : map.get(rv.node).keySet()) {
                if (!set.contains(nbrs)) {
                    pq.add(new Pair(nbrs, rv.s + nbrs, rv.cost + map.get(rv.node).get(nbrs)));
                }
            }
        }
    }

    class Pair {
        int node;
        String s;
        int cost;

        Pair(int node, String s, int cost) {
            this.node = node;
            this.s = s;
            this.cost = cost;
        }

        @Override
        public String toString() {
            return this.node + " " + this.s + " " + "@" + this.cost;
        }
    }

    public static void main(String[] args) {
        Dijikstart dj = new Dijikstart(7);
        dj.AddEdge(1, 4, 2);
        dj.AddEdge(1, 2, 4);
        dj.AddEdge(2, 3, 5);
        dj.AddEdge(3, 4, 1);
        dj.AddEdge(4, 5, 6);
        dj.AddEdge(5, 6, 11);
        dj.AddEdge(7, 5, 1);
        dj.AddEdge(6, 7, 3);
        dj.minCost(1);
    }
}
