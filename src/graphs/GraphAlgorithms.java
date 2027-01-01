import java.util.*;

/**
 * Graph algorithms practice:
 * - Cycle detection in an undirected graph
 * - Topological sorting (Kahn's algorithm, directed acyclic graphs)
 * - Dijkstra's shortest path (non-negative edge weights)
 * Compile: javac GraphAlgorithms.java && java GraphAlgorithms
 */
public class GraphAlgorithms {
    private static class WeightedEdge {
        int to;
        int weight;
        WeightedEdge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class State {
        int node;
        int distance;
        State(int node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    // Cycle detection for an undirected graph.
    public static boolean hasUndirectedCycle(int vertices, List<List<Integer>> adj) {
        boolean[] visited = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            if (!visited[i] && cycleDfs(i, -1, visited, adj)) {
                return true;
            }
        }
        return false;
    }

    private static boolean cycleDfs(int node, int parent, boolean[] visited,
                                    List<List<Integer>> adj) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (cycleDfs(neighbor, node, visited, adj)) return true;
            } else if (neighbor != parent) {
                return true;
            }
        }
        return false;
    }

    // Topological ordering for a directed acyclic graph (Kahn's algorithm).
    // Returns an empty list if a cycle exists.
    public static List<Integer> topologicalSort(int vertices, List<List<Integer>> adj) {
        int[] indegree = new int[vertices];
        for (int u = 0; u < vertices; u++) {
            for (int v : adj.get(u)) indegree[v]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < vertices; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) queue.offer(neighbor);
            }
        }
        return order.size() == vertices ? order : new ArrayList<>();
    }

    // Dijkstra for a weighted directed graph with non-negative weights.
    public static int[] dijkstra(int vertices, List<List<WeightedEdge>> adj, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.distance));
        pq.offer(new State(source, 0));

        while (!pq.isEmpty()) {
            State current = pq.poll();
            if (current.distance != dist[current.node]) continue;

            for (WeightedEdge edge : adj.get(current.node)) {
                if (current.distance <= Integer.MAX_VALUE - edge.weight) {
                    int newDistance = current.distance + edge.weight;
                    if (newDistance < dist[edge.to]) {
                        dist[edge.to] = newDistance;
                        pq.offer(new State(edge.to, newDistance));
                    }
                }
            }
        }
        return dist;
    }

    // Helper to create an empty adjacency list.
    public static List<List<Integer>> createGraph(int vertices) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
        return adj;
    }

    public static void main(String[] args) {
        // Topological sort example: 0 -> 1, 0 -> 2, 1 -> 3, 2 -> 3
        List<List<Integer>> directed = createGraph(4);
        directed.get(0).add(1);
        directed.get(0).add(2);
        directed.get(1).add(3);
        directed.get(2).add(3);
        System.out.println("Topological order: " + topologicalSort(4, directed));

        // Undirected cycle example.
        List<List<Integer>> undirected = createGraph(3);
        undirected.get(0).add(1); undirected.get(1).add(0);
        undirected.get(1).add(2); undirected.get(2).add(1);
        undirected.get(2).add(0); undirected.get(0).add(2);
        System.out.println("Has undirected cycle: " + hasUndirectedCycle(3, undirected));

        // Dijkstra example.
        List<List<WeightedEdge>> weighted = new ArrayList<>();
        for (int i = 0; i < 4; i++) weighted.add(new ArrayList<>());
        weighted.get(0).add(new WeightedEdge(1, 4));
        weighted.get(0).add(new WeightedEdge(2, 1));
        weighted.get(2).add(new WeightedEdge(1, 2));
        weighted.get(1).add(new WeightedEdge(3, 1));
        weighted.get(2).add(new WeightedEdge(3, 5));
        System.out.println("Shortest distances from 0: " + Arrays.toString(dijkstra(4, weighted, 0)));
    }
}
