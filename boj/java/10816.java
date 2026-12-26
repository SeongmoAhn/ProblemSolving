import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        // 배열  입력받고 이분탐색을 위해 정렬
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);

        // 테스트 케이스만큼 반복
        int T = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        while (T-- > 0) {
            System.out.print(getCount(arr, Integer.parseInt(st.nextToken())) + " ");
        }
    }

    // 배열에 target 값의 개수를 반환
    private static int getCount(int[] arr, int target) {
        return upperBound(arr, target) - lowerBound(arr, target);
    }

    // lower bound 인덱스 반환
    private static int lowerBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int val = arr[mid];

            if (val >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // lower bound 인덱스 반환
    private static int upperBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int val = arr[mid];

            if (val > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}
