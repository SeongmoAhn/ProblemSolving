import java.util.*;
import java.io.*;

class Main {
    static int L, R, C;
    static char[][][] graph;
    static Pos S;

    static int[] dz = {-1, 1, 0, 0, 0, 0};
    static int[] dy = {0, 0, -1, 1, 0, 0};
    static int[] dx = {0, 0, 0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            L = Integer.parseInt(st.nextToken());
            R = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());
            if (L == 0) break;

            initInput(br);

            int time = bfs();
            if (time == 0) {
                System.out.println("Trapped!");
            } else {
                System.out.println("Escaped in " + time + " minute(s).");
            }
        }
    }

    static int bfs() {
        Queue<Pos> q = new ArrayDeque<>();
        q.add(S);
        graph[S.z][S.y][S.x] = '#';

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int i = 0; i < 6; i++) {
                int nz = cur.z + dz[i];
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (canMove(nz, ny, nx)) {
                    if (graph[nz][ny][nx] == 'E') {
                        return cur.time;
                    }

                    q.add(new Pos(nz, ny, nx, cur.time + 1));
                    graph[nz][ny][nx] = '#';
                }
            }
        }

        return 0;
    }

    static char getTile(Pos p) {
        return graph[p.z][p.y][p.x];
    }

    static boolean canMove(int z, int y, int x) {
        return (z >= 0) && (z < L)
        && (y >= 0) && (y < R)
        && (x >= 0) && (x < C)
        && graph[z][y][x] != '#';
    }

    static class Pos {
        int z, y, x;
        int time;

        public Pos(int z, int y, int x, int t) {
            this.z = z;
            this.y = y;
            this.x = x;
            this.time = t;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        graph = new char[L][R][C];
        for (int l = 0; l < L; l++) {
            for (int i = 0; i < R; i++) {
                graph[l][i] = br.readLine().toCharArray();
                for (int j = 0; j < C; j++) {
                    if (graph[l][i][j] == 'S') {
                        S = new Pos(l, i, j, 1);
                    }
                }
            }
            br.readLine();
        }
    }
}
