import java.util.*;
import java.io.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());
        Set<String> set = new HashSet<>();
        while (T-- > 0) {
            set.add(br.readLine());
        }

        List<String> list = new ArrayList<>(set);
        list.sort(Comparator
            .comparingInt(String::length)
            .thenComparing(Comparator.naturalOrder()));

        for (String str : list) {
            System.out.println(str);
        }
    }
}
