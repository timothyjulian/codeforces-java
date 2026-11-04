import java.io.*;
import java.util.*;

public class ANumbersOnTheBoard {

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
        int l = in.nextInt();
        int r = in.nextInt();

        if (l == 0 && r == 0) {
            out.println(0);
        } else if ((l < 0 && r < 0) || (l > 0 && r > 0)) {
            out.println(Math.abs(r - l));
        } else {
            int result = Math.abs(r + l);
            if (result == 0 || result == 1) {
                out.println(0);
            } else {
                out.println(result - 1);
            }
        }



    }
}
