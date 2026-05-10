import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjList;
    private Map<Integer, Vertex> vertices;

    public Graph() {
        adjList = new HashMap<>();
        vertices = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        vertices.put(v.getId(), v);
        adjList.putIfAbsent(v.getId(), new ArrayList<>());
    }
    public void addEdge(int from, int to) {
        if (adjList.containsKey(from) && adjList.containsKey(to)) {
            adjList.get(from).add(to);
            adjList.get(to).add(from); // Добавляем обратную связь
        }
    }
    public void printGraph() {
        for (int v : adjList.keySet()) {
            System.out.println("Vertex " + v + " is connected to: " + adjList.get(v));
        }
    }
    public void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        boolean isSmallGraph = vertices.size() <= 10;
        if (isSmallGraph) System.out.print("BFS Order: ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (isSmallGraph) System.out.print(current + " ");

            for (int neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        if (isSmallGraph) System.out.println();
    }
    public void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        boolean isSmallGraph = vertices.size() <= 10;

        if (isSmallGraph) System.out.print("DFS Order: ");
        dfsHelper(start, visited, isSmallGraph);
        if (isSmallGraph) System.out.println();
    }
    private void dfsHelper(int current, Set<Integer> visited, boolean isSmallGraph) {
        visited.add(current);
        if (isSmallGraph) System.out.print(current + " ");

        for (int neighbor : adjList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited, isSmallGraph);
            }
        }
    }
}