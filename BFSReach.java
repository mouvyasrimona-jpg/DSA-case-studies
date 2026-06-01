import java.util.*;

public class BFSReach {

    static Set<String> bfsBounded(Map<String, List<String>> adj,
                                  String source,
                                  int maxDepth) {

        Set<String> visited = new HashSet<>();
        visited.add(source);

        Queue<String> queue = new LinkedList<>();
        Queue<Integer> depths = new LinkedList<>();

        queue.add(source);
        depths.add(0);

        Set<String> reached = new HashSet<>();

        while (!queue.isEmpty()) {

            String u = queue.poll();
            int depth = depths.poll();

            if (depth == maxDepth)
                continue;

            for (String v : adj.getOrDefault(u, Collections.emptyList())) {

                if (!visited.contains(v)) {

                    visited.add(v);
                    reached.add(v);

                    queue.add(v);
                    depths.add(depth + 1);
                }
            }
        }

        return reached;
    }

    public static void main(String[] args) {

        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D", "E"));
        graph.put("C", Arrays.asList("E", "F"));
        graph.put("D", Arrays.asList("G"));
        graph.put("E", Arrays.asList("G", "H"));
        graph.put("F", Arrays.asList("H", "I"));
        graph.put("G", new ArrayList<>());
        graph.put("H", new ArrayList<>());
        graph.put("I", new ArrayList<>());

        Set<String> result = bfsBounded(graph, "A", 3);

        System.out.println("Reachable users within depth 3:");
        System.out.println(result);
    }
}