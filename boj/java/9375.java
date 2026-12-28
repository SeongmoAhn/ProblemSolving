import java.util.*;
import java.io.*;

class Main {
    static int T;
    static int N;
    static Map<String, Integer> map;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            initInput(br);
            System.out.println(getCase());
        }
    }

    static int getCase() {
        int ret = 1;

        for (int n : map.values()) {
            ret *= n + 1;
        }

        return ret - 1;
    }

    static void initInput(BufferedReader br) throws IOException {
        map = new HashMap<>();
        N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            st.nextToken();
            map.merge(st.nextToken(), 1, Integer::sum);
        }
    }
}
