import java.util.*;
import java.io.*;

class Main {
    static int N;
    static Tile[] tiles;

    public static void main(String[] args) throws IOException {
        initInput();
        System.out.print(getMaxDp() + " " + getMinDp());
    }

    static int getMaxDp() {
        Tile[] maxDp = new Tile[N + 1];
        maxDp[0] = new Tile(0, 0, 0);

        for (int i = 1; i <= N; i++) {
            int one = tiles[i].one + Math.max(maxDp[i - 1].one, maxDp[i - 1].two);
            int two = tiles[i].two + maxDp[i - 1].getMax();
            int three = tiles[i].three + Math.max(maxDp[i - 1].two, maxDp[i - 1].three);

            maxDp[i] = new Tile(one, two, three);
        }

        return maxDp[N].getMax();
    }

    static int getMinDp() {
        Tile[] minDp = new Tile[N + 1];
        minDp[0] = new Tile(0, 0, 0);

        for (int i = 1; i <= N; i++) {
            int one = tiles[i].one + Math.min(minDp[i - 1].one, minDp[i - 1].two);
            int two = tiles[i].two + minDp[i - 1].getMin();
            int three = tiles[i].three + Math.min(minDp[i - 1].two, minDp[i - 1].three);

            minDp[i] = new Tile(one, two, three);
        }

        return minDp[N].getMin();
    }

    static class Tile {
        final int one, two, three;

        public Tile(int o, int t, int th) {
            this.one = o;
            this.two = t;
            this.three = th;
        }

        public int getMax() {
            return Math.max(one, Math.max(two, three));
        }

        public int getMin() {
            return Math.min(one, Math.min(two, three));
        }
    }

    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());

        tiles = new Tile[N + 1];
        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            
            tiles[i] = new Tile(a, b, c);
        }
    }
}
