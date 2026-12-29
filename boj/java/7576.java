import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static int[][] graph;
    static Queue<Pos> q;

    static int[] dy = new int[]{-1, 1, 0, 0};
    static int[] dx = new int[]{0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(tomatoTime());
    }

    static int tomatoTime() {
        bfs();

        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (graph[i][j] == 0) {
                    return -1;
                }
                ans = Math.max(ans, graph[i][j]);
            }
        }
        return ans - 1;
    }

    static int bfs() {
        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isArea(ny, nx) && graph[ny][nx] == 0) {
                    q.add(new Pos(ny, nx));
                    graph[ny][nx] = graph[cur.y][cur.x] + 1;
                }
            }
        }
        return 0;
    }

    static boolean isArea(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < R) && (x < C);
    }

    static class Pos {
        int y, x;

        public Pos(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        C = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        graph = new int[R][C];
        q = new LinkedList<>();
        
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                graph[i][j] = Integer.parseInt(st.nextToken());
                if (graph[i][j] == 1) {
                    q.add(new Pos(i, j));
                }
            }
        }
    }
}
