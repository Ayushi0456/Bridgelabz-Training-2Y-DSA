import java.util.*;

public class NetworkGraph {
    static Map<String, List<String>> graph = new HashMap<>();

    static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    public static void main(String[] args) {
        addEdge("R1","R2");
        addEdge("R1","R3");
        addEdge("R2","R4");
        addEdge("R3","R4");
        addEdge("R4","R5");
        addEdge("R5","R6");

        bfs("R1","R6");
    }

    static void bfs(String start, String end) {
        Queue<String> q = new LinkedList<>();
        Map<String, Integer> dist = new HashMap<>();
        Set<String> visited = new HashSet<>();

        q.add(start);
        visited.add(start);
        dist.put(start, 0);

        while (!q.isEmpty()) {
            String curr = q.poll();

            for (String nei : graph.get(curr)) {
                if (!visited.contains(nei)) {
                    visited.add(nei);
                    dist.put(nei, dist.get(curr) + 1);
                    q.add(nei);
                }
            }
        }

        System.out.println("Minimum hops: " + dist.get(end));
    }
}
