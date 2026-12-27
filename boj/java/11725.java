import java.util.*;
import java.io.*;

class Main {
    static int N;
    static ArrayList<Integer>[] tree;
    static int[] parents;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        getParents(1);
        printParents();
    }

    static void getParents(int node) {
        for (int cur : tree[node]) {
            if (cur == 1 || parents[cur] != 0) continue;

            parents[cur] = node;
            getParents(cur);
        }
    }

    static void printParents() {
        for (int i = 2; i <= N; i++) {
            System.out.println(parents[i]);
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());

        tree = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            tree[i] = new ArrayList<Integer>();
        }

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n1 = Integer.parseInt(st.nextToken()), n2 = Integer.parseInt(st.nextToken());
            tree[n1].add(n2);
            tree[n2].add(n1);
        }

        parents = new int[N + 1];
    }
}
