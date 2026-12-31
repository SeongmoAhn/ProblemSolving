import java.util.*;
import java.io.*;

class Main {
    static int N;
    static List<Integer>[] friends;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        System.out.print(countInviting());
    }

    static int countInviting() {
        int cnt = 0;
        boolean[] visited = new boolean[N + 1];
        visited[1] = true;

        for (int friend : friends[1]) {
            if (!visited[friend]) {
                cnt++;
                visited[friend] = true;
            }

            for (int ffriend : friends[friend]) {
                if (!visited[ffriend]) {
                    cnt++;
                    visited[ffriend] = true;
                }
            }
        }

        return cnt;
    }

    @SuppressWarnings("unchecked")
    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        friends = new List[N + 1];
        for (int i = 1; i <= N; i++) {
            friends[i] = new ArrayList<>();
        }

        StringTokenizer st;
        while (M-- > 0) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()); 
            int b = Integer.parseInt(st.nextToken()); 
            friends[a].add(b);
            friends[b].add(a);
        }
    }
}
