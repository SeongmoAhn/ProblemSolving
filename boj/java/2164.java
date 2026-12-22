import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= N; i++) {
            q.add(i);
        }

        int ans = 0;
        while (!q.isEmpty()) {
            ans = q.poll();
            if (q.isEmpty()) {
                break;
            }
            q.add(q.poll());
        }
        System.out.print(ans);

        sc.close();
    }
}
