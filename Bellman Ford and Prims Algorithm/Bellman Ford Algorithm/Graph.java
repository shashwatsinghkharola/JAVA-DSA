import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Graph {
    private HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();

    public Graph(int n) {
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void addEdge(int u, int v, int cost) {
        map.get(u).put(v, cost);

    }

    public void BellmanFord(int src) {
        int v = map.size();
        int dist[] = new int[v + 1];
        for (int i = 1; i <= v; i++) {
            dist[i] = 10000_000;
        }
        dist[src] = 0;
        List<EdgePair> ll = AllEdges() ; 
        for (int i = 1; i <= v; i++) {
            for (EdgePair p : ll) {
                if(i==v && dist[p.u] > dist[p.v] + p.cost){
                    System.out.println("-ve wt cycle exist");
                    break ; 
                }

                else if (dist[p.u] > dist[p.v] + p.cost) {
                    dist[p.u] = dist[p.v] + p.cost;
                }
            }
        }

        System.out.println(Arrays.toString(dist));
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
