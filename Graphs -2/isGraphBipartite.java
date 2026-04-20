import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class isGraphBipartite {
    
        public boolean isBipartite(int[][] graph) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        for (int i = 0; i < graph.length; i++) {
            if (map.containsKey(i))
                continue;
            q.add(new Pair(i, 0));
            while (!q.isEmpty()) {
                Pair rv = q.poll();
                if (map.containsKey(rv.node)) {
                    if(map.get(rv.node)!=rv.dist){
                        return false ; 
                    }else{
                        continue ; 
                    }
                }
                map.put(rv.node, rv.dist);
                for (int nbrs : graph[rv.node]) {
                    if(!map.containsKey(nbrs)){
                    q.add(new Pair(nbrs, rv.dist + 1));
                    }
                }
            }
        }

        return true;
    }
}

class Pair {
    int node;
    int dist;

    Pair(int node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

