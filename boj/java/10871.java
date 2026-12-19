import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), X = sc.nextInt();
        while (N-- > 0) {
            int a = sc.nextInt();
            if (a < X)
                System.out.print(a + " ");
        }

        sc.close();
    }
}
