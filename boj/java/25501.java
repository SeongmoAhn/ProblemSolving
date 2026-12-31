import java.util.*;
import java.io.*;

class Main {
    static int cnt;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            String str = br.readLine();

            cnt = 0;
            System.out.print(isPalindrome(str) + " ");
            System.out.println(cnt);
        }
    }

    static int isPalindrome(String str) {
        return recursion(str, 0, str.length() - 1);
    }

    static int recursion(String str, int l, int r) {
        cnt++;

        if (l >= r) return 1;
        else if (str.charAt(l) != str.charAt(r)) return 0;
        else return recursion(str, l + 1, r - 1);
    }

    static void initInput(BufferedReader br) throws IOException {
    }
}
