import java.util.*;

public class SimpleDijkstra {

    public static void dijkstra(int[][] graph, int start) {

        int n = graph.length;
        int[] distance = new int[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            distance[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        distance[start] = 0;

        for (int i = 0; i < n - 1; i++) {

            int u = findMinDistance(distance, visited);
            visited[u] = true;

            for (int v = 0; v < n; v++) {

                if (!visited[v] &&
                      graph[u][v] != 0 &&
                      distance[u] != Integer.MAX_VALUE &&
                      distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }


        for (int i = 0; i < n; i++) {
            System.out.println("Відстань від " + start + " до " + i + " = " + distance[i]);
        }
    }

    private static int findMinDistance(int[] distance, boolean[] visited) {

        int min = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < distance.length; i++) {
            if (!visited[i] && distance[i] < min) {
                min = distance[i];
                minIndex = i;
            }
        }

        return minIndex;
    }

    public static void main(String[] args) {

        int[][] graph = {
              {0, 1, 4, 0},
              {1, 0, 2, 5},
              {4, 2, 0, 1},
              {0, 5, 1, 0}
        };

        dijkstra(graph, 0);
    }
}