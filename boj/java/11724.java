import java.util.*;
import java.io.*;

class Main {
    static boolean[] visited;
    static Queue<Integer> q;
    static List<Integer>[] graph;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        visited = new boolean[N + 1];
        q = new ArrayDeque<>();

        graph = new LinkedList[N + 1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new LinkedList<>();
        }
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n1 = Integer.parseInt(st.nextToken());
            int n2 = Integer.parseInt(st.nextToken());
            graph[n1].add(n2);
            graph[n2].add(n1);
        }

        int cnt = 0;
        for (int i = 1; i <= N; i++) {
            if (!visited[i]) {
                cnt++;
                bfs(i);
            }
        }
        System.out.print(cnt);
    }

    static void bfs(int n) {
        q.add(n);
        visited[n] = true;

        while (!q.isEmpty()) {
            int cur = q.poll();

            for (Integer node : graph[cur]) {
                if (!visited[node]) {
                    q.add(node);
                    visited[node] = true;
                }
            }
        }
    }
}
