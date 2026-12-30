import java.io.*;
import java.util.*;

public class BEatingContest {

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }

    static PrintWriter out = new PrintWriter(System.out);

    public static void main(String[] args) {
        FastReader in = new FastReader();

        int t = 1;
        t = in.nextInt();

        while (t-- > 0) {
            solve(in);
        }

        out.flush();
    }

    static void solve(FastReader in) {
        int n = in.nextInt();
        int m = in.nextInt();
        int x = in.nextInt();
        int y = in.nextInt();

        if(x == 1 || y == 1 || x == n || y == m) {
            out.println("Alice");
            return;
        }

        int totalBox = n * m;
        int validFinalBox = 1;
        if(x - 1 >= 1) validFinalBox++;
        if(y - 1 >= 1) validFinalBox++;
        if(x + 1 <= n) validFinalBox++;
        if(y + 1 <= m) validFinalBox++;

        // out.println(validFinalBox);
        int exchangeBox = totalBox - validFinalBox;
        // out.println(exchangeBox);
        if(exchangeBox % 2 == 0) {
            out.println("Bob");
        } else {
            out.println("Alice");
        }
    }
}
