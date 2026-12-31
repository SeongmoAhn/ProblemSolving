import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] cnt = new int[4];
        int T = Integer.parseInt(br.readLine());

        StringTokenizer st;
        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            cnt[idx(st.nextToken())] += Integer.parseInt(st.nextToken());
        }

        boolean ring = false;
        for (int c : cnt) {
            if (c == 5) ring = true;
        }
        System.out.print(ring ? "YES" : "NO");
    }

    static int idx(String str) {
        Map<String, Integer> map = new HashMap<>(Map.of(
            "STRAWBERRY", 0,
            "BANANA", 1,
            "LIME", 2,
            "PLUM", 3
        ));

        return map.get(str);
    }
}
