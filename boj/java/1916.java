import java.util.*;
import java.io.*;

class Main {
    static final int INF = Integer.MAX_VALUE;

    static int N, S, E;
    static List<Node>[] graph;

    public static void main(String[] args) throws IOException {
        initInput();
        System.out.print(dijkstra());
    }

    static int dijkstra() {
        int[] dist = new int[N + 1];
        Arrays.fill(dist, INF);
        dist[S] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(S, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.cost > dist[cur.idx]) continue;
            if (cur.idx == E) return cur.cost;

            for (Node next : graph[cur.idx]) {
                int cost = cur.cost + next.cost;

                if (cost >= dist[next.idx]) continue;

                if (cost < dist[next.idx]) {
                    dist[next.idx] = cost;
                    pq.add(new Node(next.idx, cost));
                }
            }
        }

        return dist[E];
    }

    static class Node implements Comparable<Node> {
        final int idx, cost;

        public Node(int i, int c) {
            this.idx = i;
            this.cost = c;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.cost, other.cost);
        }
    }

    @SuppressWarnings("unchecked")
    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        graph = new List[N + 1];
        for (int i = 1; i <= N; i++) {
            graph[i] = new ArrayList<>();
        }

        while (M-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            graph[from].add(new Node(to, cost));
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        S = Integer.parseInt(st.nextToken());
        E = Integer.parseInt(st.nextToken());
    }
}
