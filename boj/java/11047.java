import java.util.*;
import java.io.*;

class Main {
    static int N, K;
    static int[] coins;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(greedy());
    }

    static int greedy() {
        int sum = 0;
        for (int i = coins.length - 1; i >= 0; i--) {
            int coin = coins[i];

            while (K >= coin) {
                sum++;
                K -= coin;
            }
        }
        return sum;
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        coins = new int[N];
        for (int i = 0; i < N; i++) {
            coins[i] = Integer.parseInt(br.readLine());
        }
    }
}
