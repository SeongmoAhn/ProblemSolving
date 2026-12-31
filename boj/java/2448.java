import java.util.*;
import java.io.*;

class Main {
    static char[][] tree;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        tree = new char[N][N * 2 - 1];
        for (char[] row : tree) {
            Arrays.fill(row, ' ');
        }

        recur(N, 0, N - 1);
        print(N);
    }

    static void recur(int n, int row, int col) {
        if (n == 3) {
            tree[row][col] = '*';

            tree[row + 1][col - 1] = tree[row + 1][col + 1] = '*';

            for (int i = -2; i <= 2; i++) {
                tree[row + 2][col + i] = '*';
            }
        } else {
            int half = n / 2;

            recur(half, row, col);
            recur(half, row + half, col - half);
            recur(half, row + half, col + half);
        }
    }

    static void print(int N) {
        StringBuilder sb = new StringBuilder();

        for (char[] row : tree) {
            sb.append(row).append('\n');
        }

        System.out.print(sb);
    }
}
