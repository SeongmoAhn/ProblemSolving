import java.util.*;
import java.io.*;

class Main {
    static int N, M;
    static int[] trees;

    public static void main(String[] args) throws IOException {
        input(new BufferedReader(new InputStreamReader(System.in)));

        System.out.print(getMaxTreeLen());
    }

    static void input(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        trees =  new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            trees[i] = Integer.parseInt(st.nextToken());
        }
    }

    static int getMaxTreeLen() {
        Arrays.sort(trees);

        int left = 1;
        int right = trees[N - 1];

        while (left <= right) {
            int cut = (left + right) / 2;

            long sum = 0;
            for (int tree : trees) {
                sum += tree > cut ? tree - cut : 0;
            }

            if (sum >= M) {
                left = cut + 1;
            } else {
                right = cut - 1;
            }
        }

        return right;
    }
}
