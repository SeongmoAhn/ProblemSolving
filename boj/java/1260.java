import java.util.*;
import java.io.*;

class Main {
    static int N, S;
    static List<Integer>[] graph;
    static boolean[] visited;
    static StringBuilder sb;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        dfs(S);
        System.out.println(sb);

        bfs();
    }

    static void dfs(int n) {
        sb.append(n).append(' ');
        visited[n] = true;

        for (int node : graph[n]) {
            if (!visited[node]) {
                dfs(node);
            }
        }
    }

    static void bfs() {
        visited = new boolean[N + 1];
        Queue<Integer> q = new ArrayDeque<>();

        q.add(S);
        visited[S] = true;

        sb = new StringBuilder();
        while (!q.isEmpty()) {
            int cur = q.poll();
            sb.append(cur).append(' ');

            for (int node : graph[cur]) {
                if (!visited[node]) {
                    q.add(node);
                    visited[node] = true;
                }
            }
        }

        System.out.print(sb);
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());

        sb = new StringBuilder();
        visited = new boolean[N + 1];
        graph = new List[N + 1];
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

        for (int i = 1; i <= N; i++) {
            Collections.sort(graph[i]);
        }
    }
}
