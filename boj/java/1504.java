import java.util.*;
import java.io.*;

class Main {
    static final int INF = 200_000_000;
    static int V, V1, V2;
    static List<Node>[] graph;

    public static void main(String[] args) throws IOException {
        initInput();

        int[] fromStart = dijkstra(1);
        int[] fromV1 = dijkstra(V1);
        int[] fromV2 = dijkstra(V2);

        int path1 = fromStart[V1] + fromV1[V2] + fromV2[V];
        int path2 = fromStart[V2] + fromV2[V1] + fromV1[V];

        int ans = Math.min(path1, path2);

        System.out.print(ans >= INF ? -1 : ans);
    }

    static int[] dijkstra(int start) {
        int[] dist = new int[V + 1];
        Arrays.fill(dist, INF);
        dist[start] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(start, 0));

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
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        graph = new List[V + 1];
        for (int i = 1; i <= V; i++) {
            graph[i] = new ArrayList<>();
        }

        while (E-- > 0) {
            st = new StringTokenizer(br.readLine());

            int n1 = Integer.parseInt(st.nextToken());
            int n2 = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            graph[n1].add(new Node(n2, cost));
            graph[n2].add(new Node(n1, cost));
        }

        st = new StringTokenizer(br.readLine());
        V1 = Integer.parseInt(st.nextToken());
        V2 = Integer.parseInt(st.nextToken());
    }
}
