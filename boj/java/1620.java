import java.util.*;
import java.io.*;

class Main {
    static String[] names;
    static Map<String, Integer> numbers;
    static int N, M;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        initInput(br);
        poketmonMaster(br);
    }

    static void poketmonMaster(BufferedReader br) throws IOException {
        StringBuilder sb = new StringBuilder();

        while (M-- > 0) {
            String str = br.readLine();

            if (Character.isDigit(str.charAt(0))) {
                sb.append(names[Integer.parseInt(str)]).append('\n');
            } else {
                sb.append(String.valueOf(numbers.get(str))).append('\n');
            }
        }

        System.out.print(sb);
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        names = new String[N + 1];
        numbers = new HashMap<>();

        for (int i = 1; i <= N; i++) {
            String poketmon = br.readLine();

            names[i] = poketmon;
            numbers.put(poketmon, i);
        }
    }
}
