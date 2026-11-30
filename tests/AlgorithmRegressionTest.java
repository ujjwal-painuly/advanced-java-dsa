import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

public class AlgorithmRegressionTest {
    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String message) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(message + ": expected " + Arrays.toString(expected)
                + ", got " + Arrays.toString(actual));
        }
    }

    private static void testDijkstraFromNonZeroSource() {
        @SuppressWarnings("unchecked")
        ArrayList<dijkstra.Edge>[] graph = new ArrayList[4];
        for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        graph[2].add(new dijkstra.Edge(2, 1, 2));
        graph[1].add(new dijkstra.Edge(1, 0, 5));
        graph[2].add(new dijkstra.Edge(2, 0, 10));

        assertArrayEquals(
            new int[] {7, 2, 0, Integer.MAX_VALUE},
            dijkstra.shortestPaths(graph, 2),
            "Dijkstra must start from the requested source and preserve unreachable vertices"
        );
    }

    private static void testDijkstraRejectsNegativeWeights() {
        @SuppressWarnings("unchecked")
        ArrayList<dijkstra.Edge>[] graph = new ArrayList[2];
        graph[0] = new ArrayList<>();
        graph[1] = new ArrayList<>();
        graph[0].add(new dijkstra.Edge(0, 1, -1));

        try {
            dijkstra.shortestPaths(graph, 0);
            throw new AssertionError("Dijkstra must reject negative edge weights.");
        } catch (IllegalArgumentException expected) {
            // Expected: Dijkstra is only correct for non-negative edge weights.
        }
    }

    private static void testDijkstraRejectsNegativeWeightsInDisconnectedComponent() {
        @SuppressWarnings("unchecked")
        ArrayList<dijkstra.Edge>[] graph = new ArrayList[4];
        for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();

        graph[0].add(new dijkstra.Edge(0, 1, 3));
        graph[2].add(new dijkstra.Edge(2, 3, -4));

        try {
            dijkstra.shortestPaths(graph, 0);
            throw new AssertionError("Dijkstra must validate negative edges in unreachable components too.");
        } catch (IllegalArgumentException expected) {
            // Expected: the complete graph must satisfy Dijkstra's preconditions.
        }
    }

    private static void testDijkstraRejectsInvalidDestination() {
        @SuppressWarnings("unchecked")
        ArrayList<dijkstra.Edge>[] graph = new ArrayList[2];
        graph[0] = new ArrayList<>();
        graph[1] = new ArrayList<>();
        graph[0].add(new dijkstra.Edge(0, 2, 1));

        try {
            dijkstra.shortestPaths(graph, 0);
            throw new AssertionError("Dijkstra must reject an edge destination outside the graph.");
        } catch (IllegalArgumentException expected) {
            // Expected: invalid adjacency indexes must fail with a clear argument error.
        }
    }

    private static void testDijkstraRejectsMissingAdjacencyList() {
        @SuppressWarnings("unchecked")
        ArrayList<dijkstra.Edge>[] graph = new ArrayList[2];
        graph[0] = new ArrayList<>();
        graph[1] = null;

        try {
            dijkstra.shortestPaths(graph, 0);
            throw new AssertionError("Dijkstra must reject a missing adjacency list.");
        } catch (IllegalArgumentException expected) {
            // Expected: every vertex needs an initialized adjacency list.
        }
    }

    private static void testTreeDiameterEdgeCases() {
        assertEquals(0, diameterofbinarytree.diameter(null), "Empty tree diameter");
        assertEquals(0, diameterofbinarytree.diameter(new diameterofbinarytree.node(1)),
            "Single-node tree diameter");

        diameterofbinarytree.node oneChild = new diameterofbinarytree.node(1);
        oneChild.left = new diameterofbinarytree.node(2);
        assertEquals(1, diameterofbinarytree.diameter(oneChild),
            "A root with one leaf child has diameter one");

        diameterofbinarytree.node balanced = new diameterofbinarytree.node(1);
        balanced.left = new diameterofbinarytree.node(2);
        balanced.right = new diameterofbinarytree.node(3);
        assertEquals(2, diameterofbinarytree.diameter(balanced),
            "A root with two leaf children has diameter two");

        diameterofbinarytree.node chain = new diameterofbinarytree.node(1);
        chain.left = new diameterofbinarytree.node(2);
        chain.left.left = new diameterofbinarytree.node(3);
        chain.left.left.left = new diameterofbinarytree.node(4);
        assertEquals(3, diameterofbinarytree.diameter(chain),
            "A four-node chain has diameter three");
    }

    private static void testRecursiveDfsOrderAndVisitedState() {
        @SuppressWarnings("unchecked")
        ArrayList<dfsgraph.Edge>[] graph = new ArrayList[4];
        for (int i = 0; i < graph.length; i++) graph[i] = new ArrayList<>();
        graph[0].add(new dfsgraph.Edge(0, 1));
        graph[0].add(new dfsgraph.Edge(0, 2));
        graph[1].add(new dfsgraph.Edge(1, 3));

        boolean[] visited = new boolean[graph.length];
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            dfsgraph.dfs(graph, visited, 0);
            dfsgraph.dfs(graph, visited, 0);
        } finally {
            System.setOut(originalOut);
        }

        String traversal = output.toString(StandardCharsets.UTF_8).trim();
        if (!"0 1 3 2".equals(traversal)) {
            throw new AssertionError("DFS must visit vertices in recursive depth-first order; got: " + traversal);
        }
        for (boolean wasVisited : visited) {
            if (!wasVisited) throw new AssertionError("DFS must mark every reachable vertex as visited.");
        }
    }

    public static void main(String[] args) {
        testDijkstraFromNonZeroSource();
        testDijkstraRejectsNegativeWeights();
        testDijkstraRejectsNegativeWeightsInDisconnectedComponent();
        testDijkstraRejectsInvalidDestination();
        testDijkstraRejectsMissingAdjacencyList();
        testTreeDiameterEdgeCases();
        testRecursiveDfsOrderAndVisitedState();
        System.out.println("PASS: advanced graph and tree regression tests");
    }
}
