import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[] numbers;
    static int[] dp;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(makeDp());
    }

    static int makeDp() {
        int ans = 0;

        dp = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            int max = dp[0];
            for (int j = 0; j < i; j++) {
                if (numbers[j] < numbers[i] && dp[j] > max) {
                    max = dp[j];
                }
            }
            dp[i] = max + 1;
            
            ans = Math.max(ans, dp[i]);
        }

        return ans;
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());

        numbers = new int[N + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
        }
    }
}
