import java.util.*;
import java.io.*;

class Main {
    static int[] numbers;
    static int[] sum;
    static Index[] idxs;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        StringBuilder sb = new StringBuilder();
        for (Index idx : idxs) {
            sb.append(getSum(idx)).append('\n');
        }
        System.out.print(sb);
    }

    static int getSum(Index idx) {
        return sum[idx.end] - sum[idx.start - 1];
    }

    static class Index {
        int start, end;

        public Index(int s, int e) {
            this.start = s;
            this.end = e;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        numbers = new int[N + 1];
        sum = new int[N + 1];
        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            numbers[i] = Integer.parseInt(st.nextToken());
            sum[i] = numbers[i] + sum[i - 1];
        }

        idxs = new Index[M];
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            idxs[i] = new Index(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }
    }
}
