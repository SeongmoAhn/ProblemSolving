import java.util.*;
import java.io.*;

class Main {
    static int N;
    static Time[] times;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        sort();
        int sum = 0;
        int idx = 1;
        for (Time time : times) {
            sum += time.time * idx;
            idx++;
        }
        System.out.print(sum);
    }

    static void sort() {
        Arrays.sort(times, ((a, b) -> b.time - a.time));
    }

    static class Time {
        int time, idx;

        public Time(int t, int i) {
            this.time = t;
            this.idx = i;
        }
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());

        times = new Time[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            times[i] = new Time(Integer.parseInt(st.nextToken()), i);
        }
    }
}
