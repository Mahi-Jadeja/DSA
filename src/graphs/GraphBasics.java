import java.util.*;

/**
 * Graph basics practice: adjacency list representation.
 * Compile: javac GraphBasics.java && java GraphBasics
 */
public class GraphBasics {
    private final int vertices;
    private final List<List<Integer>> adj;

    public GraphBasics(int vertices) {
        this.vertices = vertices;
        adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // For an undirected graph, add the edge in both directions.
    public void addUndirectedEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // For a directed graph, add only u -> v.
    public void addDirectedEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        adj.get(u).add(v);
    }

    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + adj.get(i));
        }
    }

    public List<List<Integer>> getAdjacencyList() {
        return adj;
    }

    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= vertices) {
            throw new IllegalArgumentException("Invalid vertex: " + vertex);
        }
    }

    public static void main(String[] args) {
        GraphBasics graph = new GraphBasics(5);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 4);
        graph.printGraph();
    }
}
