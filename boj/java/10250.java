import java.util.*;
import java.io.*;

class Main {
    static int R, C, N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        StringTokenizer st;
        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            R = Integer.parseInt(st.nextToken());
            C = Integer.parseInt(st.nextToken());
            N = Integer.parseInt(st.nextToken());
            int floor = (N - 1) % R + 1;
            int room = (N - 1) / R + 1;

            System.out.println(floor * 100 + room);
        }
    }
}
