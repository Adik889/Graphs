public class Experiment {
    public void runTraversals(Graph g) {
        int startVertex = 0;
        long startBFS = System.nanoTime();
        g.bfs(startVertex);
        long endBFS = System.nanoTime();
        long startDFS = System.nanoTime();
        g.dfs(startVertex);
        long endDFS = System.nanoTime();

        printResults(endBFS - startBFS, endDFS - startDFS);
    }
    public void printResults(long bfsTime, long dfsTime) {
        System.out.println("BFS Execution Time: " + bfsTime + " ns");
        System.out.println("DFS Execution Time: " + dfsTime + " ns");
        System.out.println("-------------------------------------------------");
    }

    public void runMultipleTests() {
        int[] sizes = {10, 30, 100};

        for (int size : sizes) {
            System.out.println("\n=== Testing Graph with " + size + " vertices ===");
            Graph g = new Graph();
            for (int i = 0; i < size; i++) {
                g.addVertex(new Vertex(i));
            }
            for (int i = 0; i < size - 1; i++) {
                g.addEdge(i, i + 1);
            }
            g.addEdge(size - 1, 0);

            if (size == 10) {
                System.out.println("Graph Structure:");
                g.printGraph();
                System.out.println();
            }

            runTraversals(g);
        }
    }
}