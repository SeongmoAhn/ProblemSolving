import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] cnt = new int[10];
        char[] nums = sc.next().toCharArray();
        for (char ch : nums) {
            cnt[ch - '0']++;
        }
        cnt[6] = (cnt[6] + cnt[9] + 1) / 2;
        cnt[9] = 0;
        int ans = 0;
        for (int i = 0; i < 10; i++) {
            ans = Math.max(ans, cnt[i]);
        }
        System.out.println(ans);

        sc.close();
    }
}
