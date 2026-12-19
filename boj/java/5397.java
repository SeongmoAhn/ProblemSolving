import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            LinkedList<Character> list = new LinkedList<>();
            ListIterator<Character> iter = list.listIterator();
            for (char ch : br.readLine().toCharArray()) {
                if (ch == '<') {
                    if (iter.hasPrevious())
                        iter.previous();
                } else if (ch == '>') {
                    if (iter.hasNext())
                        iter.next();
                } else if (ch == '-') {
                    if (iter.hasPrevious()) {
                        iter.previous();
                        iter.remove();
                    }
                } else {
                    iter.add(ch);
                }
            }

            StringBuilder sb = new StringBuilder();
            for (char ch : list) {
                sb.append(ch);
            }
            System.out.println(sb);
        }
    }
}
