import java.util.*;

public class TopologicalSort {

    public static void buildGraph(String[][] edges,Map<String, List<String>> graph,Map<String, Integer> inDegree) {

        for (String[] edge : edges) {
            String u = edge[0];
            String v = edge[1];

            graph.get(u).add(v);
            inDegree.put(v, inDegree.get(v) + 1);
        }
    }

    public static void topologicalSort(Map<String, List<String>> graph,Map<String, Integer> inDegree) {

        Queue<String> queue = new LinkedList<>();

        for (String node : inDegree.keySet()) {
            if (inDegree.get(node) == 0) {
                queue.add(node);
            }
        }

        List<String> topoOrder = new ArrayList<>();

        while (!queue.isEmpty()) {
            String node = queue.poll();
            topoOrder.add(node);

            for (String neighbor : graph.get(node)) {
                inDegree.put(neighbor, inDegree.get(neighbor) - 1);

                if (inDegree.get(neighbor) == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (topoOrder.size() != inDegree.size()) {
            System.out.println("Invalid schedule: cycle detected");
        } else {
            System.out.println("Valid study order:");
            for (String course : topoOrder) {
                System.out.print(course + " ");
            }
        }
    }

    public static void main(String[] args) {

        String[] nodes = {"MA1","MA2","CS1","CS2","DS1","ALG"};

        String[][] edges = {
                {"MA1","MA2"},
                {"MA1","CS1"},
                {"CS1","CS2"},
                {"MA2","DS1"},
                {"DS1","ALG"}
        };

        Map<String, List<String>> graph = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();

        for (String node : nodes) {
            graph.put(node, new ArrayList<>());
            inDegree.put(node, 0);
        }

        buildGraph(edges, graph, inDegree);

        topologicalSort(graph, inDegree);
    }
}