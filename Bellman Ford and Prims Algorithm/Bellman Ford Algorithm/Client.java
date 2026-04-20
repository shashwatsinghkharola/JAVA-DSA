public class Client {
    public static void main(String[] args) {
        Graph g = new Graph(5);
        g.addEdge(1, 2, 8);
        g.addEdge(1, 3, 4);
        g.addEdge(1, 4, 5);
        g.addEdge(3, 4, -2);
        g.addEdge(4, 5, 4);
        g.addEdge(5, 2, 1);
        g.addEdge(2, 5, 2);
        g.BellmanFord(1);
    }
}
