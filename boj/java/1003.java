import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 41;
    static int[][] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        makeDp();

        StringBuilder sb = new StringBuilder();
        while (T-- > 0) {
            int n = Integer.parseInt(br.readLine());
            sb.append(dp[0][n])
            .append(' ')
            .append(dp[1][n])
            .append('\n');
        }
        System.out.print(sb);
    }

    static void makeDp() {
        dp = new int[2][SIZE];
        dp[0][0] = dp[1][1] = 1;

        for (int i = 2; i < SIZE; i++) {
            dp[0][i] = dp[0][i - 1] + dp[0][i - 2];
            dp[1][i] = dp[1][i - 1] + dp[1][i - 2];
        }
    }
}
