import java.util.*;
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Stack<Integer> s = new Stack<>();
        int N = Integer.parseInt(br.readLine());
        while (N-- > 0) {
            int a = Integer.parseInt(br.readLine());
            if (a == 0) {
                s.pop();
            } else {
                s.push(a);
            }
        }
        ListIterator<Integer> it = s.listIterator();
        int sum = 0;
        while (it.hasNext()) {
            sum += it.next();
        }
        System.out.print(sum);
    }
}
