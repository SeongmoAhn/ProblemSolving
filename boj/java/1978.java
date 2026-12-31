import java.util.*;
import java.io.*;

class Main {
    static final int SIZE = 1000;

    static boolean[] isPrime;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        makePrime();

        int cnt = 0;
        while (T-- > 0) {
            int n = Integer.parseInt(st.nextToken());
            cnt += isPrime[n] ? 1 : 0;
        }
        System.out.print(cnt);
    }

    static void makePrime() {
        isPrime = new boolean[SIZE + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i <= SIZE; i++) {
            if (!isPrime[i]) continue;

            for (int j = i * i; j <= SIZE; j += i) {
                isPrime[j] = false;
            }
        }
    } 
}
