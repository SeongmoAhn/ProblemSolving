import java.util.*;
import java.io.*;

class Main {
    static int R, C;
    static char[][] graph;
    static int[][] fireTime;
    static Pos start;
    static Queue<Pos> q;

    static final int[] dy = new int[]{0, 0, -1, 1};
    static final int[] dx = new int[]{-1, 1, 0, 0};

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        fireBfs();
        System.out.print(escapeBfs());
    }

    static void fireBfs() {
        while (!q.isEmpty()) {
            Pos cur = q.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (isArea(ny, nx) && fireTime[ny][nx] == 0 && graph[ny][nx] != '#') {
                    fireTime[ny][nx] = fireTime[cur.y][cur.x] + 1;
                    q.add(new Pos(ny, nx));
                }
            }
        }
    }

    static String escapeBfs() {
        q.add(start);
        graph[start.y][start.x] = '#';

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            if (canLive(cur.y, cur.x)) {
                return String.valueOf(cur.time);
            }
                        

            for (int i = 0; i < 4; i++) {
                int ny = cur.y + dy[i];
                int nx = cur.x + dx[i];

                if (canMove(ny, nx, cur.time + 1)) {
                    q.add(new Pos(ny, nx, cur.time + 1));
                    graph[ny][nx] = '#';
                }
            }
        }
        return "IMPOSSIBLE";
    }

    static boolean canLive(int y, int x) { return (y == 0) || (x == 0) || (y == R - 1) || (x == C - 1); }

    static boolean canMove(int y, int x, int time) { 
        return isArea(y, x) 
            && (graph[y][x] == '.')
            && (fireTime[y][x] == 0 || time < fireTime[y][x]);
    }

    static boolean isArea(int y, int x) { return (y >= 0) && (x >= 0) && (y < R) && (x < C); }

    static class Pos {
        int y, x;
        int time;
        
        public Pos(int y, int x) {
            this(y, x, 0);
        }
        
        public Pos(int y, int x, int time) {
            this.y = y;
            this.x = x;
            this.time = time;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        q = new ArrayDeque<>();

        graph = new char[R][C];
        fireTime = new int[R][C];
        for (int i = 0; i < R; i++) {
            String str = br.readLine();
            for (int j = 0; j < C; j++) {
                graph[i][j] = str.charAt(j);

                if (graph[i][j] == 'J') {
                    start = new Pos(i, j, 1);
                } else if (graph[i][j] == 'F') {
                    q.add(new Pos(i, j));
                    fireTime[i][j] = 1;
                }
            }
        }
    }
}
