import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        double sum = 0;
        int max = 0;
        for (int i = 0; i < N; i++) {
            String s = st.nextToken();
            sum += Double.parseDouble(s);
            max = Math.max(max, Integer.parseInt(s));
        }

        System.out.print(sum * 100 / max / N);
    }
}
