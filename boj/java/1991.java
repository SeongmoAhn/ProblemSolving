import java.util.*;
import java.io.*;

class Main {
    static int N;
    static Node[] tree;

    public static void main(String[] args) throws IOException {
        initInput(new BufferedReader(new InputStreamReader(System.in)));

        preOrder(0); System.out.println();
        inOrder(0); System.out.println();
        postOrder(0);
    }

    static void initInput(BufferedReader br) throws IOException {
        N = Integer.parseInt(br.readLine());
        tree = new Node[N];

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int node = toInt(st.nextToken());
            int left = toInt(st.nextToken());
            int right = toInt(st.nextToken());

            tree[node] = new Node(left, right);
        }
    }

    static void preOrder(int node) {
        if (node == -1) return;

        System.out.print(toAlp(node));
        preOrder(tree[node].left);
        preOrder(tree[node].right);
    }

    static void inOrder(int node) {
        if (node == -1) return;

        inOrder(tree[node].left);
        System.out.print(toAlp(node));
        inOrder(tree[node].right);
    }

    static void postOrder(int node) {
        if (node == -1) return;

        postOrder(tree[node].left);
        postOrder(tree[node].right);
        System.out.print(toAlp(node));
    }


    static int toInt(String str) {
        if (str.equals(".")) return -1;
        return str.charAt(0) - 'A';
    }

    static char toAlp(int num) {
        return (char) ('A' + num);
    }

    static class Node {
        int left;
        int right;

        Node(int left, int right) {
            this.left = left;
            this.right = right;
        }
    }
}
