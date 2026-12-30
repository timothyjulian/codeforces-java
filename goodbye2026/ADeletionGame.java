import java.io.*;
import java.util.*;

public class ADeletionGame {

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
        int[] a = new int[n];
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                set.add(a[i] + a[j]);
            }
        }

        // out.println(set);

        int count = 0;
        for(int i = 0; i < n; i++) {
            if(set.contains(a[i])) count++;
        }

        out.println(count);
    }
}
