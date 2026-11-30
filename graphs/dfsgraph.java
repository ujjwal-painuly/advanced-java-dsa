import java.util.ArrayList;

public class dfsgraph {
    static class Edge {
        int src;
        int dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public static void creategraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 3));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 5));
        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 5));
        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));
        graph[6].add(new Edge(6, 5));
    }

    // Recursive depth-first traversal. Each vertex is visited at most once.
    public static void dfs(ArrayList<Edge>[] graph, boolean[] visit, int start) {
        if (graph == null || visit == null || graph.length != visit.length) {
            throw new IllegalArgumentException("Graph and visited array must have the same size.");
        }
        if (start < 0 || start >= graph.length || visit[start]) {
            return;
        }

        visit[start] = true;
        System.out.print(start + " ");
        for (Edge edge : graph[start]) {
            if (edge.dest >= 0 && edge.dest < graph.length && !visit[edge.dest]) {
                dfs(graph, visit, edge.dest);
            }
        }
    }

    public static void dfs2(ArrayList<Edge>[] graph, boolean[] visit, int start) {
        dfs(graph, visit, start);
    }

    public static void main(String[] args) {
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        creategraph(graph);
        boolean[] visit = new boolean[graph.length];

        for (int i = 0; i < v; i++) {
            if (!visit[i]) {
                dfs(graph, visit, i);
            }
        }
    }
}
