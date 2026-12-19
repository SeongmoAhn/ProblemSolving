import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = String.valueOf(sc.nextInt() * sc.nextInt() * sc.nextInt());
        int[] cnt = new int[10];
        for (char ch : n.toCharArray()) {
            cnt[ch - '0']++;
        }
        for (int i = 0; i < 10; i++) {
            System.out.println(cnt[i]);
        }
        sc.close();
    }
}
