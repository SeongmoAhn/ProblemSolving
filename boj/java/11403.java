import java.util.*;
import java.io.*;

class Main {
    static int N;
    static List<Integer>[] graph;
    static boolean[][] isLinked;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            bfs(i);

            for (int j = 0; j < N; j++) {
                sb.append(isLinked[i][j] ? 1 : 0).append(' ');
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    static void bfs(int start) {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(start);

        while (!q.isEmpty()) {
            int cur = q.poll();

            for (int next : graph[cur]) {
                if (!isLinked[start][next]) {
                    q.add(next);
                    isLinked[start][next] = true;
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        graph = new List[N];
        for (int i = 0; i < N; i++) graph[i] = new ArrayList<>();
        isLinked = new boolean[N][N];

        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                if (st.nextToken().equals("1")) {
                    graph[i].add(j);
                }
            }
        }
    }
}
