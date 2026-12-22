import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Queue<Integer> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String command = st.nextToken();

            if (command.equals("push")) {
                q.add(Integer.parseInt(st.nextToken()));
            } else if (command.equals("pop")) {
                sb.append(q.isEmpty() ? -1 : q.poll()).append('\n');
            } else if (command.equals("size")) {
                sb.append(q.size()).append('\n');
            } else if (command.equals("empty")) {
                sb.append(q.isEmpty() ? 1 : 0).append('\n');
            } else if (command.equals("front")) {
                sb.append(q.isEmpty() ? -1 : q.peek()).append('\n');
            } else if (command.equals("back")) {
                sb.append(q.isEmpty() ? -1 : ((LinkedList<Integer>) q).peekLast()).append('\n');
            }
        }

        System.out.print(sb);
    }
}
