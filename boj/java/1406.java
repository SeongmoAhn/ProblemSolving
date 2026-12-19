import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        LinkedList<Character> list = new LinkedList<>();
        for (char ch : br.readLine().toCharArray()) {
            list.addLast(ch);
        }

        ListIterator<Character> iter = list.listIterator(list.size());
        int N = Integer.parseInt(br.readLine());
        while (N-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            if (command.equals("P")) {
                char ch = st.nextToken().charAt(0);
                iter.add(ch);
            } else if (command.equals("L")) {
                if (iter.hasPrevious())
                    iter.previous();
            } else if (command.equals("D")) {
                if (iter.hasNext())
                    iter.next();
            } else {
                if (iter.hasPrevious()) {
                    iter.previous();
                    iter.remove();
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char ch : list) {
            sb.append(ch);
        }
        System.out.print(sb);
    }
}
