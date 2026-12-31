import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 301;

    static int N;
    static int[] stairs;
    static int[] dp;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        
        makeDp();
        System.out.print(dp[N]);
    }

    static void makeDp() {
        dp = new int[SIZE];
        dp[1] = stairs[1];
        dp[2] = stairs[1] + stairs[2];

        for (int i = 3; i < SIZE; i++) {
            dp[i] = stairs[i] + Math.max(dp[i - 2], dp[i - 3] + stairs[i - 1]);
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        stairs = new int[SIZE];
        for (int i = 1; i <= N; i++) {
            stairs[i] = Integer.parseInt(br.readLine());
        }
    }
}
