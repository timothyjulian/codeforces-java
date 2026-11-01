import java.io.*;
import java.util.*;

public class AFractionAndSix {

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
        int m = in.nextInt();
        int n = in.nextInt();

        String p = in.nextLine();
        String q = in.nextLine();

        // System.out.printf("%d %d %s %s\n", m, n, p, q);
        
        int[] alphabet = new int[26];
        for(int i = 0; i < p.length(); i++) {
            int alphIndex = p.charAt(i) - 'a';
            // System.out.println(alphIndex);
            alphabet[alphIndex]++;
        }

        for(int i = 0; i < q.length(); i++) {
            int alphIndex = q.charAt(i) - 'a';
            alphabet[alphIndex]--;
            if (alphabet[alphIndex] < 0) {
                System.out.println("NO");
                return;
            }
        }

        String ans = "";
        for(int i = 0; i < alphabet.length; i++) {
            String alph = alphabet[i] == 0 ? "" : String.valueOf((char) (i + 'a'));
            ans += alph.repeat(alphabet[i]);
        }

        // System.out.println(ans);


        if("isx".equals(ans)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }


    }
}
