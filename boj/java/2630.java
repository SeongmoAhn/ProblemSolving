import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[][] graph;
    static int[] cnt = new int[2];

    public static void main(String[] args) throws IOException {
        initInput();

        recur(N, 0, 0);
        System.out.print(cnt[0] + "\n" + cnt[1]);
    }

    static void recur(int size, int y, int x) {
        int color = graph[y][x];
        if (size == 1) {
            cnt[color]++;
            return;
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (color != graph[y + i][x + j]) {
                    int half = size / 2;
                    recur(half, y, x);
                    recur(half, y, x + half);
                    recur(half, y + half, x);
                    recur(half, y + half, x + half);
                    return;
                }
            }
        }

        cnt[color]++;
    }

    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        graph = new int[N][N];

        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                graph[i][j] = Integer.parseInt(st.nextToken());
            }
        }
    }
}
