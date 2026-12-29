import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 501;

    static int row, col;
    static int[][] graph;
    static boolean[][] visited;
    static int[] dy = new int[]{0, 0, 1, -1};
    static int[] dx = new int[]{1, -1, 0, 0};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        int cnt = 0;
        int ans = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (!visited[i][j] && graph[i][j] == 1) {
                    ans = Math.max(bfs(i, j), ans);
                    cnt++;
                }
            }
        }
        System.out.println(cnt);
        System.out.println(ans);
    }

    static int bfs(int y, int x) {
        Queue<Pos> q = new LinkedList<>();
        q.add(new Pos(y, x));
        visited[y][x] = true;
        int cnt = 0;

        while (!q.isEmpty()) {
            Pos cur = q.poll();
            cnt++;

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isArea(ny, nx) && !visited[ny][nx] && graph[ny][nx] == 1) {
                    visited[ny][nx] = true;
                    q.add(new Pos(ny, nx));
                }
            }
        }
        return cnt;
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());

        row = Integer.parseInt(st.nextToken());
        col = Integer.parseInt(st.nextToken());
        graph = new int[row][col];
        visited = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < col; j++) {
                graph[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }

    static boolean isArea(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < row) && (x < col);
    }

    static class Pos {
        int y, x;

        public Pos(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }
}
