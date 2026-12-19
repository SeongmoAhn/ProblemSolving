import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] alp = new int[26];
        for (char ch : sc.next().toCharArray()) {
            alp[ch - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            System.out.print(alp[i] + " ");
        }

        sc.close();
    }
}
