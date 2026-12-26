import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken()), b = Integer.parseInt(st.nextToken());
        int[] A = new int[a];
        HashSet<Integer> B = new HashSet<>();

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < a; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < b; i++) {
            B.add(Integer.parseInt(st.nextToken()));
        }

        Arrays.sort(A);
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        for (int n : A) {
            if (!B.contains(n)) {
                cnt++;
                sb.append(n).append(" ");
            }
        }
        System.out.println(cnt);
        System.out.print(sb);
    }
}
