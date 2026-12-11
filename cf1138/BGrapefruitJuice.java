import java.util.*;
import java.io.*;
import java.math.*;

public class BGrapefruitJuice {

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
        // Solve here
        int n = in.nextInt();
        int k = in.nextInt();
        int p = in.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Arrays.sort(arr);

        long answer = 0;

        // out.println(Arrays.toString(arr));
        for(int i = 0; i < n; i+=k) {
            long sum = 0;
            long count = 0;
            for(int j = i; j < Math.min(n, i+k); j++) {
                sum += arr[j];
                count++;
                // out.println(arr[j]);
            }

            if (count != k) {
                answer += sum;
            } else {
                answer += Math.max(sum, p);
            }
            // out.println(answer);
        }

        out.println(answer);

    }
}
