import java.util.*;
import java.io.*;

class Main {
    static final int INF = Integer.MAX_VALUE;

    static int V, S;
    static List<Node>[] graph;

    public static void main(String[] args) throws IOException {
        initInput();
        
        printDist(dijkstra());
    }

    static int[] dijkstra() {
        int[] dist = new int[V + 1];
        Arrays.fill(dist, INF);
        dist[S] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(S, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();

            if (cur.cost > dist[cur.idx]) continue;

            for (Node next : graph[cur.idx]) {
                int cost = cur.cost + next.cost;

                if (cost < dist[next.idx]) {
                    dist[next.idx] = cost;
                    pq.add(new Node(next.idx, cost));
                }
            }
        }

        return dist;
    }

    static void printDist(int[] dist) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= V; i++) {
            sb.append(dist[i] == INF ? "INF" : dist[i]).append('\n');
        }
        System.out.print(sb);
    }

    static class Node implements Comparable<Node> {
        int idx, cost;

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

        StringTokenizer st = new StringTokenizer(br.readLine());
        V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        S = Integer.parseInt(br.readLine());

        graph = new List[V + 1];
        for (int i = 1; i <= V; i++) {
            graph[i] = new ArrayList<>();
        }

        while (E-- > 0) {
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            graph[from].add(new Node(to, cost));
        }
    }
}
