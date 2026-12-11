import java.util.*;
import java.io.*;
import java.math.*;

public class APicnicForTwo {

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
        int l = in.nextInt();
        int a = in.nextInt();
        int b = in.nextInt();
        Set<Integer> aSet = new HashSet<>();
        Set<Integer> bSet = new HashSet<>();

        int i = 0;
        boolean aFound = false;
        boolean bFound = false;
        while(true) {
            int aIndex = a * i % l;
            int bIndex = b * i % l;
            if (aSet.contains(aIndex)) {
                aFound = true;
            }
            if (bSet.contains(bIndex)) {
                bFound = true;
            }
            aSet.add(aIndex);
            bSet.add(bIndex);
            if (aFound && bFound) {
                break;
            }
            i++;
        }

        int answer = 0;
        for (Integer aSet2 : aSet) {
            if (bSet.contains(aSet2)) {
                answer++;
            }
        }

        // out.println(aSet);
        // out.println(bSet);
        out.println(answer);

    }
}
