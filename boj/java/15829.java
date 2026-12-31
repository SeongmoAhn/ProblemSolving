import java.util.*;
import java.io.*;

class Main {
    static final int R = 31;
    static final int MOD = 1_234_567_891;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int len = Integer.parseInt(br.readLine());
        String str = br.readLine();
        hash(str);
    }

    static void hash(String str) {
        long hash = 0;
        long pow = 1;

        for (int i = 0; i < str.length(); i++) {
            int cur = str.charAt(i) - 'a';

            hash = (hash + (cur + 1) * pow) % MOD;
            pow = pow * R % MOD;
        }

        System.out.print(hash);
    }
}
