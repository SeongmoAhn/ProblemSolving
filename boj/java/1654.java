import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int K = Integer.parseInt(st.nextToken()), N = Integer.parseInt(st.nextToken());
        int[] arr = new int[K];
        for (int i = 0; i < K; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(arr);
        System.out.print(upperBound(arr, N));
    }

    static long upperBound(int[] arr, int target) {
        long left = 1;
        long right = arr[arr.length - 1];

        while (left <= right) {
            long mid = (left + right) / 2;

            int cnt = 0;
            for (int len : arr) {
                cnt += len / mid;
            }

            if (cnt >= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }
}
