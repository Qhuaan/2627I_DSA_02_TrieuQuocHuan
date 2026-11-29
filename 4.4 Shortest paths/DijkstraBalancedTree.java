import java.util.*;

public class DijkstraBalancedTree {
    static final long INF = Long.MAX_VALUE / 4;

    static class Edge {
        int to;
        long w;

        Edge(int to, long w) {
            this.to = to;
            this.w = w;
        }
    }

    static class Node implements Comparable<Node> {
        int u;
        long dist;

        Node(int u, long dist) {
            this.u = u;
            this.dist = dist;
        }

        public int compareTo(Node o) {
            if (this.dist != o.dist) return Long.compare(this.dist, o.dist);
            return Integer.compare(this.u, o.u);
        }
    }

    public static long[] dijkstra(int n, List<List<Edge>> adj, int s) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        TreeSet<Node> set = new TreeSet<>();
        set.add(new Node(s, 0));

        while (!set.isEmpty()) {
            Node cur = set.pollFirst();
            int u = cur.u;

            for (Edge e : adj.get(u)) {
                if (dist[u] + e.w < dist[e.to]) {
                    set.remove(new Node(e.to, dist[e.to]));
                    dist[e.to] = dist[u] + e.w;
                    set.add(new Node(e.to, dist[e.to]));
                }
            }
        }
        return dist;
    }
}