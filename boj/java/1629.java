import java.util.*;
import java.io.*;

class Main {
    static long A, B, MOD;
    static Map<Long, Long> map = new HashMap<>();

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(new BufferedReader(new InputStreamReader(System.in)).readLine());
        A = Long.parseLong(st.nextToken());
        B = Long.parseLong(st.nextToken());
        MOD = Long.parseLong(st.nextToken());

        map.put(0L, 1L);
        map.put(1L, A % MOD);
        System.out.print(getSolution(B));
    }

    static long getSolution(long cnt) {
        if (!map.containsKey(cnt)) {
            long a = cnt / 2;
            long A = getSolution(a);

            long b = cnt - (cnt / 2);
            long B = getSolution(b);

            map.put(cnt, (A * B) % MOD);
        }

        return map.get(cnt);
    }
}
