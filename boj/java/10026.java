import java.util.*;
import java.io.*;

class Main {
    static int N;
    static char[][] RGB;
    static char[][] RB;
    static Queue<Pos> q;

    static final int[] dy = {-1, 1, 0, 0};
    static final int[] dx = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        System.out.println(countArea(RGB));
        System.out.println(countArea(RB));
    }

    static int countArea(char[][] graph) {
        int cnt = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (graph[i][j] != '.') {
                    bfs(graph, new Pos(i, j));
                    cnt++;
                }
            }
        }
        return cnt;
    }

    static void bfs(char[][] graph, Pos start) {
        q.add(start);
        char color = graph[start.y][start.x];
        graph[start.y][start.x] = '.';

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isGraph(ny, nx) && graph[ny][nx] == color) {
                    q.add(new Pos(ny, nx));
                    graph[ny][nx] = '.';
                }
            }
        }
        return ;
    }

    static boolean isGraph(int y, int x) {
        return (y >= 0) && (x >= 0) && (y < N) && (x < N);
    }

    static class Pos {
        int y, x;

        public Pos(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        RGB = new char[N][N];
        RB = new char[N][N];
        q = new ArrayDeque<>();

        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            for (int j = 0; j < N; j++) {
                char color = str.charAt(j);
                RGB[i][j] = color;
                RB[i][j] = color == 'G' ? 'R' : color;
            }
        }
    }
}
