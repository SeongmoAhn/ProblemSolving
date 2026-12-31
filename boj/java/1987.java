import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static char[][] graph;
    static boolean[] visited = new boolean[26];
    static int ans = 0;

    static final int[] dy = {-1, 1, 0, 0};
    static final int[] dx = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        initInput();

        dfs(0, 0, 1);
        System.out.print(ans);
    }

    static void dfs(int y, int x, int cnt) {
        ans = Math.max(ans, cnt);

        visited[graph[y][x] - 'A'] = true;
        for (int i = 0; i < 4; i++) {
            int ny = y + dy[i];
            int nx = x + dx[i];

            if (canMove(ny, nx)) {
                dfs(ny, nx, cnt + 1);
            }
        }
        visited[graph[y][x] - 'A'] = false;
    }

    static boolean canMove(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < R) && (x < C) && !visited[graph[y][x] - 'A'];
    }

    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        graph = new char[R][C];
        for (int i = 0; i < R; i++) {
            graph[i] = br.readLine().toCharArray();
        }
    }
}
