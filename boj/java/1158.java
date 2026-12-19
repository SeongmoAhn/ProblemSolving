import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), K = sc.nextInt();
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 1; i <= N; i++) {
            list.addLast(i);
        }

        ListIterator<Integer> iter = list.listIterator();
        System.out.print("<");
        while (!list.isEmpty()) {
            int num = 0;
            for (int i = 0; i < K; i++) {
                if (iter.hasNext()) {
                    num = iter.next();
                } else {
                    iter = list.listIterator();
                    num = iter.next();
                }
            }
            iter.remove();

            if (list.size() != N - 1)
                System.out.print(", ");
            System.out.print(num);
        }
        System.out.print(">");

        sc.close();
    }
}
