import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Kruskal {

    private HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();

    public  Kruskal(int n) {
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void addEdge(int v, int u, int cost) {
        map.get(v).put(u, cost);
        map.get(u).put(v, cost);
    }

    public void kruskal() {

        List<EdgePair> ll = AllEdges();
        Collections.sort(ll, (a, b) -> a.cost - b.cost);
        DisjointSet ds = new DisjointSet();
        for (int i : map.keySet()) {
            ds.createSet(i);
        }
        int ans = 0;
        for (EdgePair p : ll) {
            int v = p.v;
            int u = p.u;
            int cost = p.cost;
            if (ds.find(v) != ds.find(u)) {
                ans += cost;
                ds.union(v, u);
                System.out.println(p);
            }
        }

        System.out.println(ans);
    }

    public List<EdgePair> AllEdges() {
        List<EdgePair> ll = new ArrayList<>();
        for (int v : map.keySet()) {
            for (int u : map.get(v).keySet()) {
                EdgePair ep = new EdgePair(v, u, map.get(v).get(u));
                ll.add(ep);
            }
        }
        return ll;
    }

}

class EdgePair {
    int v;
    int u;
    int cost;

    public EdgePair(int v, int u, int cost) {
        this.v = v;
        this.u = u;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return this.v + "-->" + this.u + " @" + this.cost;
    }

}
