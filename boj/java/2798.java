import java.util.*;
import java.io.*;

class Main {
    static int N, M;
    static int[] cards;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        System.out.print(blackJack());
    }

    static int blackJack() {
        int ret = 0;
        for (int i = 0; i + 2 < N; i++) {
            int sum = cards[i];

            for (int j = i + 1; j + 1 < N; j++) {
                sum += cards[j];
                if (sum >= M) {
                    sum -= cards[j];
                    continue;
                }

                for (int k = j + 1; k < N; k++) {
                    if (sum + cards[k] <= M) {
                        ret = Math.max(ret, sum + cards[k]);
                    }
                }

                sum -= cards[j];
            }
        }
        return ret;
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        cards = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            cards[i] = Integer.parseInt(st.nextToken());
        }
    }
}
