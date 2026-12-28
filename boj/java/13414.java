import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int K, L;
        Set<String> set = new LinkedHashSet<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        K = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());

        while (L-- > 0) {
            String num = br.readLine();
            set.remove(num);
            set.add(num);
        }

        StringBuilder sb = new StringBuilder();
        for (String n : set) {
            if (K-- == 0) break;
            sb.append(n).append('\n');
        }

        System.out.print(sb);
    }
}
