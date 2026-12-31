import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int first = Integer.parseInt(st.nextToken());
        int before = Integer.parseInt(st.nextToken());
        boolean isAsc = first < before;

        boolean judgement = isAsc;
        int T = 6;
        while (T-- > 0) {
            int cur = Integer.parseInt(st.nextToken());
            isAsc = before < cur; 

            if (judgement != isAsc) {
                System.out.print("mixed");
                return;
            }

            before = cur;
        }

        System.out.print(isAsc ? "ascending" : "descending");
    }
}
