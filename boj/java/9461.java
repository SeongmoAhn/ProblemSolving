import java.util.*;
import java.io.*;

class Main {
    static long[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        makeDp();

        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            System.out.println(dp[Integer.parseInt(br.readLine())]);
        }
    }

    static void makeDp() {
        dp = new long[101];
        dp[1] = dp[2] = dp[3] = 1;
        dp[4] = 2;

        for (int i = 5; i < 101; i++) {
            dp[i] = dp[i - 5] + dp[i - 1];
        }
    }
}
