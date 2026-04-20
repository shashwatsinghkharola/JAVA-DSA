import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graphs {
    private HashMap<Integer, HashMap<Integer, Integer>> map;

    public Graphs(int n) {
        map = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void AddEdge(int v1, int v2, int cost) {
        map.get(v1).put(v2, cost);
        map.get(v2).put(v1, cost);
    }

    public boolean containsEdge(int v1, int v2) {
        return map.get(v1).containsKey(v2);
    }

    public boolean containsVertex(int v1) {
        return map.containsKey(v1);
    }

    public int noofEdge() {
        int sum = 0;
        for (int e : map.keySet()) {
            sum += map.get(e).size();
        }

        return sum / 2;
    }

    public void removeEdge(int v1, int v2) {
        if (containsEdge(v1, v2)) {
            map.get(v1).remove(v2);
            map.get(v2).remove(v1);
        }
    }

    public void removeVertex(int v1) {
        for (int e : map.get(v1).keySet()) {
            map.get(e).remove(v1);
        }

        map.remove(v1);

    }

    public void display() {
        for (int key : map.keySet()) {
            System.out.println(key + "=>" + map.get(key));
        }
    }

    public boolean hasPath(int src, int des, HashSet<Integer> set) {
        if (containsEdge(src, des)) {
            return true;
        }
        set.add(src);
        for (int n : map.get(src).keySet()) {
            if (!set.contains(n)) {
                if (hasPath(n, des, set))
                    return true;
            }
        }

        return false;
    }

    public void printallPath(int src, int des, HashSet<Integer> set, String s) {
        if (src == des) {
            System.out.println(s + src);
            return;
        }
        set.add(src);
        for (int n : map.get(src).keySet()) {
            if (!set.contains(n)) {
                printallPath(n, des, set, s + src);
            }
        }
        set.remove(src);

    }

    public boolean bfs(int src, int des) {
        HashSet<Integer> set = new HashSet<>();
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        while (!q.isEmpty()) {
            int rv = q.poll();
            if (set.contains(rv)) {
                continue;
            }
            set.add(rv);

            if (rv == des)
                return true;

            for (int n : map.get(rv).keySet()) {
                if (!set.contains(n)) {
                    q.add(n);
                }
            }
        }

        return false;

    }

    public boolean dfs(int src, int des) {
        HashSet<Integer> set = new HashSet<>();
        Stack<Integer> st = new Stack<>();
        st.push(src);
        while (!st.isEmpty()) {
            int rv = st.pop();
            if (set.contains(rv)) {
                continue;
            }
            set.add(rv);

            if (rv == des)
                return true;

            for (int n : map.get(rv).keySet()) {
                if (!set.contains(n)) {
                    st.push(n);
                }
            }
        }

        return false;

    }

}
