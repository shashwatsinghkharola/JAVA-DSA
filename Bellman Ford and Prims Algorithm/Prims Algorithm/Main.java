public class Main {
    public static void main(String[] args) {
        Graph ka = new Graph(7);
        ka.addEdge(1, 2, 3);
        ka.addEdge(1, 4, 4);
        ka.addEdge(2, 3, 5);
        ka.addEdge(3, 4, 6);
        ka.addEdge(4, 5, 8);
        ka.addEdge(5, 6, 2);
        ka.addEdge(5, 7, 1);
        ka.addEdge(6, 7, 9);
        ka.Prims();
    }
}
