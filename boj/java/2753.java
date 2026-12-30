import java.util.*;
import java.io.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        if (n % 4 == 0 && (n % 100 != 0 || n % 400 == 0)) {
            System.out.print(1);
        } else {
            System.out.print(0);
        }
    }
}
