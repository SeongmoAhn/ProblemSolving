import java.util.*;
import java.io.*;

class Main {
    static final int ADJUST = 10_000_000;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        boolean[] arr = new boolean[ADJUST * 2 + 1];
        while (N-- > 0) {
            arr[Integer.parseInt(st.nextToken()) + ADJUST] = true;
        }

        int T = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        while (T-- > 0) {
            int idx = Integer.parseInt(st.nextToken()) + ADJUST;
            sb.append(arr[idx] == true ? 1 : 0).append(" ");
        }
        System.out.print(sb);
    }
}
