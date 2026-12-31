import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        Set<Integer> set = new HashSet<>();
        StringTokenizer st;
        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            int x;

            if (command.equals("add")) {
                x = Integer.parseInt(st.nextToken());
                set.add(x);
            } else if (command.equals("remove")) {
                x = Integer.parseInt(st.nextToken());
                set.remove(x);
            } else if (command.equals("check")) {
                x = Integer.parseInt(st.nextToken());
                sb.append(set.contains(x) ? 1 : 0).append('\n');
            } else if (command.equals("toggle")) {
                x = Integer.parseInt(st.nextToken());
                if (set.contains(x)) {
                    set.remove(x);
                } else {
                    set.add(x);
                }
            } else if (command.equals("all")) {
                for (int i = 1; i <= 20; i++) set.add(i);
            } else { // empty
                set.clear();
            }
        }

        System.out.print(sb);
    }
}
