import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 15;

    static int[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        makeDp();

        while (T-- > 0) {
            System.out.println(dp[Integer.parseInt(br.readLine())]);
        }
    }

    static void makeDp() {
        dp = new int[SIZE];
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 4;

        for (int i = 4; i < SIZE; i++) {
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }
    }
}
