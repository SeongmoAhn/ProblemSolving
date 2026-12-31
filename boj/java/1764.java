import java.util.*;
import java.io.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Set<String> set = new HashSet<>();
        Set<String> ans = new HashSet<>();

        String str;
        while (N-- > 0) {
            str = br.readLine();
            set.add(str);
        }
        while (M-- > 0) {
            str = br.readLine();
            if (set.contains(str)) {
                ans.add(str);
            }
        }
        List<String> list = new ArrayList<>(ans);
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();
        sb.append(list.size()).append('\n');
        for (String s : list) {
            sb.append(s).append('\n');
        }
        System.out.print(sb);
    }
}
