import java.util.*;
import java.io.*;

class Main {
    static int N;
    static List<Integer>[] friends;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        int ans = 51;
        int scores[] = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            scores[i] = getScore(i);
            ans = Math.min(ans, scores[i]);
        }
        System.out.print(ans + " ");
        int cnt = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (ans == scores[i]) {
                cnt++;
                sb.append(i).append(' ');
            }
        }
        System.out.println(cnt);
        System.out.print(sb);
    }

    static int getScore(int start) {
        int[] scores = new int[N + 1];
        Queue<Integer> q = new ArrayDeque<>();

        q.add(start);
        scores[start] = 0;

        int cur = start;
        while (!q.isEmpty()) {
            cur = q.poll();

            for (int friend : friends[cur]) {
                if (scores[friend] == 0 && friend != start) {
                    q.add(friend);
                    scores[friend] = scores[cur] + 1;
                }
            }
        }

        return scores[cur];
    }

    @SuppressWarnings("unchecked")
    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        friends = new List[N + 1];
        for (int i = 1; i <= N; i++) friends[i] = new ArrayList<>();

        StringTokenizer st;
        while (true) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            if (a == -1 && b == -1) break;

            friends[a].add(b);
            friends[b].add(a);
        }
    }
}
