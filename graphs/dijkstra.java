import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class dijkstra {
    public static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void creategraph(ArrayList<Edge>[] graph, int v) {
        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));
        graph[2].add(new Edge(2, 4, 3));
        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));
        graph[3].add(new Edge(3, 5, 1));
    }

    public static class pair implements Comparable<pair> {
        int node;
        int dis;

        public pair(int node, int dis) {
            this.node = node;
            this.dis = dis;
        }

        @Override
        public int compareTo(pair other) {
            return Integer.compare(this.dis, other.dis);
        }
    }

    /**
     * Returns shortest distances from source using Dijkstra's algorithm.
     * Edge weights must be non-negative. Time: O((V + E) log V).
     */
    public static int[] shortestPaths(ArrayList<Edge>[] graph, int source) {
        if (graph == null || source < 0 || source >= graph.length) {
            throw new IllegalArgumentException("Source must be a valid graph vertex.");
        }

        int[] dist = new int[graph.length];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(source, 0));

        while (!pq.isEmpty()) {
            pair current = pq.remove();

            // Ignore stale queue entries after a shorter path has been found.
            if (current.dis != dist[current.node]) {
                continue;
            }

            for (Edge edge : graph[current.node]) {
                if (edge.wt < 0) {
                    throw new IllegalArgumentException("Dijkstra requires non-negative edge weights.");
                }

                // Prevent integer overflow when adding a path weight.
                if (current.dis > Integer.MAX_VALUE - edge.wt) {
                    continue;
                }

                int candidate = current.dis + edge.wt;
                if (candidate < dist[edge.dest]) {
                    dist[edge.dest] = candidate;
                    pq.add(new pair(edge.dest, candidate));
                }
            }
        }

        return dist;
    }

    // Kept as a printing wrapper for the original practice-program interface.
    public static void dijkstra(ArrayList<Edge>[] graph, boolean[] visit, int source) {
        if (visit == null || visit.length != graph.length) {
            throw new IllegalArgumentException("Visited array length must match the graph.");
        }

        int[] dist = shortestPaths(graph, source);
        for (int i = 0; i < dist.length; i++) {
            visit[i] = dist[i] != Integer.MAX_VALUE;
            System.out.print(dist[i] + " ");
        }
    }

    public static void main(String[] args) {
        int v = 6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        creategraph(graph, v);
        boolean[] visit = new boolean[v];
        dijkstra(graph, visit, 0);
    }
}
