import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static int[][] graph;
    static int[] dy = new int[]{-1, 1, 0, 0};
    static int[] dx = new int[]{0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(bfs(new Pos(0, 0, 1)));
    }

    static int bfs(Pos start) {
        Queue<Pos> q = new LinkedList<>();
        q.add(start);
        graph[start.y][start.x] = 0;

        while (!q.isEmpty()) {
            Pos cur = q.poll();
            if (cur.y == R - 1 && cur.x == C - 1) {
                return cur.len;
            }

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isArea(ny, nx) && graph[ny][nx] == 1) {
                    graph[ny][nx] = 0;
                    q.add(new Pos(ny, nx, cur.len + 1));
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
        int len;

        public Pos(int y, int x, int len) {
            this.y = y;
            this.x = x;
            this.len = len;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        graph = new int[R][C];
        for (int i = 0; i < R; i++) {
            String str = br.readLine();
            for (int j = 0; j < C; j++) {
                graph[i][j] = (int) (str.charAt(j) - '0');
            }
        }
    }
}
