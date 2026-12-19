import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), X;
        int[] nums = new int[N];
        for (int i = 0; i < N; i++) {
            nums[i] = sc.nextInt();
        }
        X = sc.nextInt();

        Arrays.sort(nums);
        int cnt = 0;
        int left = 0, right = N - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == X) {
                cnt++;
                left++;
                right--;
            } else if (sum < X) {
                left++;
            } else {
                right--;
            }
        }
        System.out.print(cnt);

        sc.close();
    }
}
