import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static boolean[][] graph;
    static Queue<Pos> start;
    static Queue<Pos> q;

    static final int[] dy = {-1, 1, 0, 0};
    static final int[] dx = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            initInput(br);
            System.out.println(countArea());
        }
    }

    static int countArea() {
        int cnt = 0;
        while (!start.isEmpty()) {
            Pos pos = start.poll();

            if (graph[pos.y][pos.x]) {
                cnt++;
                bfs(pos);
            }
        }
        return cnt;
    }

    static void bfs(Pos start) {
        q.add(start);
        graph[start.y][start.x] = false;

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isInGraph(ny, nx) && graph[ny][nx]) {
                    q.add(new Pos(ny, nx));
                    graph[ny][nx] = false;
                }
            }
        }
    }

    static boolean isInGraph(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < R) && (x < C);
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        C = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        graph = new boolean[R][C];
        start = new ArrayDeque<>();
        q = new ArrayDeque<>();

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            graph[y][x] = true;
            start.add(new Pos(y, x));
        }
    }

    static class Pos {
        int y, x;

        public Pos(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }
}
