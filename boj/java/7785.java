import java.util.*;
import java.io.*;

class Main {
    static Set<String> set;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));
        printWorker();
    }

    static void printWorker() {
        List<String> list = new ArrayList<>(set);
        list.sort(Collections.reverseOrder());

        StringBuilder sb = new StringBuilder();
        for (String name : list) {
            sb.append(name).append('\n');
        }
        System.out.print(sb);
    }

    static void initInput(BufferedReader br) throws IOException {
        set = new HashSet<>();

        int N = Integer.parseInt(br.readLine());
        while (N-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String name = st.nextToken();
            String work = st.nextToken();

            if (work.equals("enter")) {
                set.add(name);
            } else {
                set.remove(name);
            }
        }
    }
}
