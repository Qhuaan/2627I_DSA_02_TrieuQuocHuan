import java.util.*;

public class FloydWarshallTrace {
    static final int INF = 1000000000;
    int n;
    int[][] dist;
    int[][] next;

    public FloydWarshallTrace(int n) {
        this.n = n;
        dist = new int[n][n];
        next = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
        }
    }

    public void addEdge(int u, int v, int w) {
        if (w < dist[u][v]) {
            dist[u][v] = w;
            next[u][v] = v;
        }
    }

    public void run() {
        for (int k = 0; k < n; k++) {
            for (int u = 0; u < n; u++) {
                if (dist[u][k] == INF) continue;
                for (int v = 0; v < n; v++) {
                    if (dist[k][v] == INF) continue;
                    if (dist[u][k] + dist[k][v] < dist[u][v]) {
                        dist[u][v] = dist[u][k] + dist[k][v];
                        next[u][v] = next[u][k];
                    }
                }
            }
        }
    }

    public List<Integer> getPath(int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (next[u][v] == -1) return path;

        int curr = u;
        path.add(curr);
        while (curr != v) {
            curr = next[curr][v];
            path.add(curr);
        }
        return path;
    }

    public static void main(String[] args) {
        FloydWarshallTrace fw = new FloydWarshallTrace(4);
        fw.addEdge(0, 1, 3);
        fw.addEdge(1, 2, 1);
        fw.addEdge(2, 3, 2);
        fw.addEdge(0, 3, 10);

        fw.run();

        System.out.println("Chi phi: " + fw.dist[0][3]);
        System.out.println("Duong di: " + fw.getPath(0, 3));
    }
}