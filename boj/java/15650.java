import java.util.*;
import java.io.*;

class Main {
    static int N, M;
    static StringBuilder ans;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        for (int i = 1; i + (M - 1) <= N; i++) {
            dfs(new StringBuilder().append(i), 1, i);
        }

        System.out.print(ans);
    }

    static void dfs(StringBuilder sb, int len, int n) {
        if (len == M) {
            ans.append(sb).append('\n');
            return;
        }

        for (int i = n + 1; i <= N; i++) {
            dfs(new StringBuilder().append(sb).append(' ').append(i), len + 1, i);
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        ans = new StringBuilder();
    }
}
