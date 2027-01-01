import java.util.*;
import java.io.*;

class Main {
    static StringBuilder sb = new StringBuilder();
    static int cnt = 0;

    public static void main(String[] args) throws IOException {
        int N = initInput();
        hanoi(N, 1, 2, 3);
        System.out.println(cnt);
        System.out.print(sb);
    }

    static void hanoi(int n, int from, int mid, int to) {
        if (n == 1) {
            cnt++;
            sb.append(from).append(' ').append(to).append('\n');
            return;
        }

        hanoi(n - 1, from, to, mid);
        hanoi(1, from, mid, to);
        hanoi(n - 1, mid, from, to);
    }

    static int initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        return Integer.parseInt(br.readLine());
    }
}
