import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[][] graph;
    static int[] cnt = new int[3];

    public static void main(String[] args) throws IOException {
        initInput();

        recur(N, 0, 0);
        System.out.printf("%d\n%d\n%d", cnt[2], cnt[0], cnt[1]);
    }

    static void recur(int size, int y, int x) {
        if (isSameNumber(size, y, x)) {
            cnt[graph[y][x]]++;
            return;
        }

        int third = size / 3;
        recur(third, y, x);
        recur(third, y, x + third);
        recur(third, y, x + third * 2);
        recur(third, y + third, x);
        recur(third, y + third, x + third);
        recur(third, y + third, x + third * 2);
        recur(third, y + third * 2, x);
        recur(third, y + third * 2, x + third);
        recur(third, y + third * 2, x + third * 2);
    }

    static boolean isSameNumber(int size, int y, int x) {
        int number = graph[y][x];
        for (int i = y; i < y + size; i++) {
            for (int j = x; j < x + size; j++) {
                if (number != graph[i][j]) return false;
            }
        }
        return true;
    }

    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        graph = new int[N][N];
        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int n = Integer.parseInt(st.nextToken());
                graph[i][j] = n < 0 ? 2 : n;
            }
        }
    }
}
