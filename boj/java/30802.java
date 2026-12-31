import java.util.*;
import java.io.*;

class Main {
    static int N;
    static int[] shirts;
    static int T, P;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        int shirtBundle = 0;
        for (int shirt : shirts) {
            shirtBundle += shirt / T + (shirt % T == 0 ? 0 : 1);
        }
        System.out.println(shirtBundle);

        System.out.printf("%d %d", N / P, N % P);
    }

    static void initInput(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = next(st);

        st = new StringTokenizer(br.readLine());
        shirts = new int[6];
        for (int i = 0; i < 6; i++) shirts[i] = next(st);

        st = new StringTokenizer(br.readLine());
        T = next(st); P = next(st);
    }

    static int next(StringTokenizer st) {
        return Integer.parseInt(st.nextToken());
    }
}
