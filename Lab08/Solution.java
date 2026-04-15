import java.util.*;

class Edge {
    int dest;
    int weight;

    Edge(int d, int w) {
        dest = d;
        weight = w;
    }
}

class Graph {
    int V;
    List<List<Edge>> adj;

    static class DijkstraResult {
        int[] dist;
        int[] parent;

        DijkstraResult(int[] dist, int[] parent) {
            this.dist = dist;
            this.parent = parent;
        }
    }

    Graph(int v) {
        V = v;
        adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }
    }

    void addEdge(int src, int dest, int weight) {
        adj.get(src).add(new Edge(dest, weight));
    }

    DijkstraResult dijkstra(int src) {

        int[] dist = new int[V];
        int[] parent = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        dist[src] = 0;
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            // Skip stale queue entries that are no longer optimal.
            if (d > dist[u]) {
                continue;
            }

            for (Edge e : adj.get(u)) {

                int v = e.dest;
                int weight = e.weight;

                if (dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        return new DijkstraResult(dist, parent);
    }

    void printAdjacencyList() {
        System.out.println("Adjacency list (u -> (v, weight)):");

        for (int u = 0; u < V; u++) {
            System.out.print(nodeName(u) + " -> ");

            if (adj.get(u).isEmpty()) {
                System.out.println("[]");
                continue;
            }

            List<String> edges = new ArrayList<>();
            for (Edge e : adj.get(u)) {
                edges.add("(" + nodeName(e.dest) + ", " + e.weight + ")");
            }
            System.out.println(edges);
        }
    }

    static String nodeName(int node) {
        if (node == 0) {
            return "S0";
        }
        if (node == 1) {
            return "S1";
        }
        return "D" + node;
    }

    static String reconstructPath(int src, int dest, int[] parent) {
        if (src == dest) {
            return nodeName(src);
        }

        List<Integer> path = new ArrayList<>();
        int curr = dest;

        while (curr != -1) {
            path.add(curr);
            if (curr == src) {
                break;
            }
            curr = parent[curr];
        }

        if (path.get(path.size() - 1) != src) {
            return "No path";
        }

        Collections.reverse(path);
        List<String> namedPath = new ArrayList<>();
        for (int node : path) {
            namedPath.add(nodeName(node));
        }

        return String.join(" -> ", namedPath);
    }
}

public class Solution {

    public static void main(String[] args) {

        int V = 14;

        Graph g = new Graph(V);

        // Graph edges (based on diagram)

        g.addEdge(0, 8, 5);   // S0 -> D8
        g.addEdge(5, 0, 3);   // D5 -> S0
        g.addEdge(0, 2, 1);   // S0 -> D2

        g.addEdge(8, 7, 7);   // D8 -> D7
        g.addEdge(5, 7, 7);   // D5 -> D7

        g.addEdge(4, 5, 4);   // D4 -> D5
        g.addEdge(2, 5, 10);  // D2 -> D5
        g.addEdge(2, 11, 2);  // D2 -> D11
        g.addEdge(2, 3, 11);  // D2 -> D3
        g.addEdge(2, 10, 7);  // D2 -> D10

        g.addEdge(10, 3, 5);  // D10 -> D3

        g.addEdge(3, 9, 4);   // D3 -> D9

        g.addEdge(9, 1, 12);  // D9 -> S1

        g.addEdge(1, 3, 6);   // S1 -> D3

        g.addEdge(3, 4, 9);   // D4 -> D3
        g.addEdge(6, 4, 2);   // D4 -> D6
        g.addEdge(4, 1, 10);  // D4 -> S1

        g.addEdge(7, 6, 12);  // D6 -> D7

        g.addEdge(4, 7, 1);   // D7 -> D4


        int S0 = 0;
        int S1 = 1;

        Graph.DijkstraResult resultS0 = g.dijkstra(S0);
        Graph.DijkstraResult resultS1 = g.dijkstra(S1);

        int[] distS0 = resultS0.dist;
        int[] distS1 = resultS1.dist;

        g.printAdjacencyList();
        System.out.println();

        System.out.println("Dijkstra costs from S0:");
        for (int i = 0; i < V; i++) {
            System.out.println(Graph.nodeName(i) + " = " + (distS0[i] == Integer.MAX_VALUE ? "INF" : distS0[i]));
        }
        System.out.println();

        System.out.println("Dijkstra costs from S1:");
        for (int i = 0; i < V; i++) {
            System.out.println(Graph.nodeName(i) + " = " + (distS1[i] == Integer.MAX_VALUE ? "INF" : distS1[i]));
        }
        System.out.println();

        System.out.println("Sample shortest paths:");
        System.out.println("S0 -> D11: " + Graph.reconstructPath(S0, 11, resultS0.parent) + " (Cost: " + distS0[11] + ")");
        System.out.println("S1 -> D6: " + Graph.reconstructPath(S1, 6, resultS1.parent) + " (Cost: " + distS1[6] + ")");
        System.out.println();

        System.out.println("Terminal assignment rule: choose supplier with smaller cost; if tie, choose S0.");
        System.out.println("Terminal Assignment:");

        for (int i = 2; i <= 11; i++) {

            if (distS0[i] <= distS1[i]) {
                System.out.println("D" + i + " -> S0 (Cost: " + distS0[i] + ")");
            } else {
                System.out.println("D" + i + " -> S1 (Cost: " + distS1[i] + ")");
            }
        }
    }
}