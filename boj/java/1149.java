import java.util.*;
import java.io.*;

class Main {
    static int N;
    static RGB[] prices;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        System.out.print(makeDp());
    }

    static int makeDp() {
        int[][] dp = new int[3][N + 2];
        dp[0][1] = prices[1].r;
        dp[1][1] = prices[1].g;
        dp[2][1] = prices[1].b;

        for (int i = 2; i <= N; i++) {
            dp[0][i] = prices[i].r + Math.min(dp[1][i - 1], dp[2][i - 1]);
            dp[1][i] = prices[i].g + Math.min(dp[0][i - 1], dp[2][i - 1]);
            dp[2][i] = prices[i].b + Math.min(dp[0][i - 1], dp[1][i - 1]);
        }

        return Math.min(dp[0][N], Math.min(dp[1][N], dp[2][N]));
    }

    static class RGB {
        int r, g, b;
        public RGB(int r, int g, int b) {
            this.r = r;
            this.g = g;
            this.b = b;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());

        prices = new RGB[N + 2];
        StringTokenizer st;
        prices[0] = new RGB(0, 0, 0);
        prices[N + 1] = new RGB(0, 0, 0);
        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            prices[i] = new RGB(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
    }
}
