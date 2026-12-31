import java.util.*;
import java.io.*;

class Main {
    static int K;
    static Item[] items;

    public static void main(String[] args) throws IOException {
        initInput();

        System.out.print(knapsack());
    }

    static int knapsack() {
        int[] bag = new int[K + 1];

        for (Item item : items) {
            for (int i = K; i >= item.weight; i--) {
                bag[i] = Math.max(bag[i], bag[i - item.weight] + item.cost);
            }
        }

        return bag[K];
    }

    static class Item {
        int weight, cost;

        public Item(int w, int c) {
            this.weight = w;
            this.cost = c;
        }
    }

    static void initInput() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        items = new Item[N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int weight = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());

            items[i] = new Item(weight, cost);
        }
    }
}
