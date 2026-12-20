import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Stack<Integer> s = new Stack<>();
        while (N-- > 0) {
            String command = sc.next();
            if (command.equals("push")) {
                s.push(sc.nextInt());
            } else if (command.equals("pop")) {
                if (s.isEmpty()) {
                    System.out.println(-1);
                    continue;
                }
                System.out.println(s.pop());
            } else if (command.equals("size")) {
                System.out.println(s.size());
            } else if (command.equals("empty")) {
                System.out.println(s.isEmpty() ? 1 : 0);
            } else {
                if (s.isEmpty()) {
                    System.out.println(-1);
                    continue;
                }
                System.out.println(s.peek());
            }
        }
    }
}