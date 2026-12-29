import java.util.*;
import java.io.*;
import java.math.*;

public class AQuietHourAlarm {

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
        int a = in.nextInt();
        int d = in.nextInt();
        int l = in.nextInt();
        int r = in.nextInt();
        int k = in.nextInt();

        int diff = l - 1 - a;
        // out.println(diff);
        if (a < l || a > r) {
            k--;
        }

        if (diff >= 0) {
            int rangTimesBeforeQuiet = Math.min(diff / d, k);
            k -= rangTimesBeforeQuiet;
            if (k == 0) {
                out.println(d * rangTimesBeforeQuiet + a);
                return;
            }
            a = a + d * rangTimesBeforeQuiet;
        }
        // out.println(k);
        int afterQuiet = a + d;
        if ((a + d >= l && a + d <= r) || (a >= l && a <= r)) {
            afterQuiet = r + 1;
        }
        k--;
        out.println(afterQuiet + k * d);
    }
}
