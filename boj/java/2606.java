import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        List<Integer>[] graph = new List[N + 1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new LinkedList<>();
        }

        while (M-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n1 = Integer.parseInt(st.nextToken());
            int n2 = Integer.parseInt(st.nextToken());
            graph[n1].add(n2);
            graph[n2].add(n1);
        }

        boolean[] visited = new boolean[N + 1];
        Queue<Integer> q = new ArrayDeque<>();

        q.add(1);
        visited[1] = true;

        int cnt = 0;
        while (!q.isEmpty()) {
            int cur = q.poll();

            for (int node : graph[cur]) {
                if (!visited[node]) {
                    q.add(node);
                    visited[node] = true;
                    cnt++;
                }
            }
        }
        System.out.print(cnt);
    }
}
