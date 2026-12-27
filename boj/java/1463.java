import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 1_000_001;

    static int N;
    static int[] dp;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(getMin());
    }

    static int getMin() {
        for (int i = 2; i <= N; i++) {
            dp[i] = dp[i - 1] + 1;

            if (i % 2 == 0) {
                dp[i] = Math.min(dp[i], dp[i / 2] + 1);
            }

            if (i % 3 == 0) {
                dp[i] = Math.min(dp[i], dp[i / 3] + 1);
            }
        }

        return dp[N];
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        dp = new int[SIZE];
    }
}
