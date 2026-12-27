import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int M = Integer.parseInt(st.nextToken()), N = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        System.out.print(getCookie(arr, M));
    }

    static int getCookie(int[] arr, int people) {
        Arrays.sort(arr);
        int left = 1;
        int right = arr[arr.length - 1];

        while (left <= right) {
            int mid = (left + right) / 2;

            int cnt = 0;
            for (int n : arr) {
                cnt += n / mid;
            }

            if (cnt >= people) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }
}
