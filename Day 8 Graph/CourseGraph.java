import java.util.*;

public class CourseGraph {
    static Map<String, List<String>> graph = new HashMap<>();

    public static void addEdge(String u, String v) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.get(u).add(v);
    }

    public static void main(String[] args) {
        addEdge("CS101", "CS102");
        addEdge("CS101", "CS201");
        addEdge("CS102", "CS202");
        addEdge("MATH101", "CS201");

        // Cycle detection
        System.out.println("Cycle exists? " + hasCycle());

        // Courses before CS202
        System.out.println("Prerequisites of CS202:");
        findPrereq("CS202");

        // Topological Sort
        topoSort();
    }

    static boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        Set<String> recStack = new HashSet<>();

        for (String node : graph.keySet()) {
            if (dfsCycle(node, visited, recStack))
                return true;
        }
        return false;
    }

    static boolean dfsCycle(String node, Set<String> visited, Set<String> recStack) {
        if (recStack.contains(node)) return true;
        if (visited.contains(node)) return false;

        visited.add(node);
        recStack.add(node);

        for (String nei : graph.getOrDefault(node, new ArrayList<>())) {
            if (dfsCycle(nei, visited, recStack)) return true;
        }

        recStack.remove(node);
        return false;
    }

    static void findPrereq(String target) {
        for (String node : graph.keySet()) {
            if (graph.get(node).contains(target))
                System.out.println(node);
        }
    }

    static void topoSort() {
        Map<String, Integer> indegree = new HashMap<>();

        for (String node : graph.keySet()) {
            indegree.putIfAbsent(node, 0);
            for (String nei : graph.get(node)) {
                indegree.put(nei, indegree.getOrDefault(nei, 0) + 1);
            }
        }

        Queue<String> q = new LinkedList<>();
        for (String node : indegree.keySet()) {
            if (indegree.get(node) == 0)
                q.add(node);
        }

        System.out.println("Topological Order:");
        while (!q.isEmpty()) {
            String curr = q.poll();
            System.out.print(curr + " ");

            for (String nei : graph.getOrDefault(curr, new ArrayList<>())) {
                indegree.put(nei, indegree.get(nei) - 1);
                if (indegree.get(nei) == 0)
                    q.add(nei);
            }
        }
    }
}
