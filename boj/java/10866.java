import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        Deque<Integer> dq = new ArrayDeque<>();
        while (N-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String command = st.nextToken();
            if (command.equals("push_front")) {
                dq.addFirst(Integer.parseInt(st.nextToken()));
            } else if (command.equals("push_back")) {
                dq.addLast(Integer.parseInt(st.nextToken()));
            } else if (command.equals("pop_front")) {
                System.out.println(dq.isEmpty() ? -1 : dq.pollFirst());
            } else if (command.equals("pop_back")) {
                System.out.println(dq.isEmpty() ? -1 : dq.pollLast());
            } else if (command.equals("size")) {
                System.out.println(dq.size());
            } else if (command.equals("empty")) {
                System.out.println(dq.isEmpty() ? 1 : 0);
            } else if (command.equals("front")) {
                System.out.println(dq.isEmpty() ? -1 : dq.peekFirst());
            } else {
                System.out.println(dq.isEmpty() ? -1 : dq.peekLast());
            }
        }
    }
}
