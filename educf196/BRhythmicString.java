import java.io.*;
import java.util.*;

public class BRhythmicString {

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
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = in.nextInt();
        } 

     
        if(arr[0] == 1) {
            out.println(0);
            return;
        }

        Arrays.sort(arr);
        // out.println(Arrays.toString(arr));

        Map<Integer, Boolean> map = new HashMap<>();
        int max = 0;
        for(int i = 0; i < arr.length; i++) {
            if(map.get(arr[i]) != null && map.get(arr[i]) == true) continue;

            map.put(arr[i], true);
            int count = 1;
            for (int j = 0; j < arr.length; j++) {
                // out.println(count);
                if (i == j) continue;

                if (arr[j] % arr[i] == 0) {
                    map.put(arr[j], true);
                    count++;
                }
                // out.printf("%d %d, ", arr[j], count);
            }
            // out.println();
            max = Math.max(max, count);
        }

        out.println(arr.length - max);
    }
}
