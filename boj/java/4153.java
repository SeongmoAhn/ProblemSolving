import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st;
        while (true) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            if (a == 0 && b == 0 && c == 0) break;

            System.out.println(check(a, b, c) || check(a, c, b) || check(b, c, a) ? "right" : "wrong");
        }
    }

    static boolean check(int a, int b, int c) {
        return a * a + b * b == c * c;
    }
}
