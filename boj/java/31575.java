import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static boolean[][] graph;

    static final int[] dy = {1, 0};
    static final int[] dx = {0, 1};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(bfs());
    }

    static String bfs() {
        Queue<Pos> q = new ArrayDeque<>();
        q.add(new Pos(0, 0));
        graph[0][0] = false;

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            if (cur.y == R - 1 && cur.x == C - 1) {
                return "Yes";
            }

            for (int i = 0; i < 2; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (canMove(ny, nx)) {
                    q.add(new Pos(ny, nx));
                    graph[ny][nx] = false;
                }
            }
        }

        return "No";
    }

    static boolean canMove(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < R) && (x < C) && graph[y][x];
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

        graph = new boolean[R][C];
        for (int i = 0; i < R; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < C; j++) {
                graph[i][j] = st.nextToken().equals("1");
            }
        }
    }
}
