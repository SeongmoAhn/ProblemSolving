import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 100_001;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        boolean[] visited = new boolean[SIZE];

        if (N >= M) {
            System.out.print(N - M);
            return ;
        }

        Queue<Pos> q = new ArrayDeque<>();
        q.add(new Pos(N, 0));
        visited[N] = true;

        while (!q.isEmpty()) {
            Pos cur = q.poll();

            if (cur.x == M) {
                System.out.print(cur.time);
                return ;
            }

            int nt = cur.time + 1;
            for (int nx : new int[]{cur.x - 1, cur.x + 1, cur.x * 2}) {
                if (nx >= 0 && nx < SIZE && !visited[nx]) {
                    q.add(new Pos(nx, nt));
                    visited[nx] = true;
                }
            }
        }
    }

    static class Pos {
        int x, time;

        public Pos(int x, int time) {
            this.x = x;
            this.time = time;
        }
    }
}
