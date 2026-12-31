import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            System.out.println(getScore(br.readLine()));
        }
    }

    static int getScore(String str) {
        String[] tokens = str.split("X");
        int score = 0;
        for (String token : tokens) {
            for (int i = 1; i <= token.length(); i++) {
                score += i;
            }
        }
        return score;
    }
}
