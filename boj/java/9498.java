import java.util.*;
import java.io.*;

class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        System.out.print(n > 89 ? 'A' : n > 79 ? 'B' : n > 69 ? 'C' : n > 59 ? 'D' : 'F');
    }
}
