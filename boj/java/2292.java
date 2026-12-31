import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        if (N == 1) {
            System.out.print(1);
            return;
        }

        int cnt = 7;
        int idx = 2;
        while (true) {
            if (N <= cnt) {
                break;
            } else {
                cnt += idx++ * 6;
            }
        }
        System.out.print(idx);
    }
}
