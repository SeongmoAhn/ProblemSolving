import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        for (int i = 1; i <= N; i++) {
            int n = i;
            String str = String.valueOf(i);
            for (char ch : str.toCharArray()) {
                n += (int) ch - '0';
            }
            if (n == N) {
                System.out.print(i);
                return;
            }
        }
        System.out.print(0);
    }
}
