import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = 10;
        boolean[] visited = new boolean[42];
        int cnt = 0;
        while (T-- > 0) {
            int num = Integer.parseInt(br.readLine());
            int idx = num % 42;

            if (!visited[idx]) {
                visited[idx] = true;
                cnt++;
            }
        }
        System.out.print(cnt);
    }
}
