import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 1001;
    static final int MOD = 10007;

    static int[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        makeDp();
        System.out.print(dp[n]);
    }

    static void makeDp() {
        dp = new int[SIZE];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i < SIZE; i++) {
            dp[i] = (dp[i - 1] + dp[i - 2]) % MOD;
        }
    }
}
