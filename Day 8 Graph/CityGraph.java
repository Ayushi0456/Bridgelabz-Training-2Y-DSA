import java.util.*;

class Pair {
    String node;
    int weight;

    Pair(String n, int w) {
        node = n;
        weight = w;
    }
}

public class CityGraph {
    static Map<String, List<Pair>> graph = new HashMap<>();

    static void addEdge(String u, String v, int w, boolean bidir) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.get(u).add(new Pair(v, w));

        if (bidir) {
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(v).add(new Pair(u, w));
        }
    }

    public static void main(String[] args) {
        addEdge("A", "B", 5, false);
        addEdge("B", "C", 3, true);
        addEdge("A", "D", 7, true);
        addEdge("D", "E", 2, false);
        addEdge("C", "E", 4, false);

        bfs("A", "E");
    }

    static void bfs(String start, String end) {
        Queue<String> q = new LinkedList<>();
        Map<String, String> parent = new HashMap<>();
        Set<String> visited = new HashSet<>();

        q.add(start);
        visited.add(start);

        while (!q.isEmpty()) {
            String curr = q.poll();

            if (curr.equals(end)) break;

            for (Pair nei : graph.getOrDefault(curr, new ArrayList<>())) {
                if (!visited.contains(nei.node)) {
                    visited.add(nei.node);
                    parent.put(nei.node, curr);
                    q.add(nei.node);
                }
            }
        }

        List<String> path = new ArrayList<>();
        String curr = end;

        while (curr != null) {
            path.add(curr);
            curr = parent.get(curr);
        }

        Collections.reverse(path);
        System.out.println("Path: " + path);
    }
}
