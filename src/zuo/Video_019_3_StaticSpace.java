package zuo;
// 测试链接 : https://www.nowcoder.com/practice/cb82a97dcd0d48a7b1f4ee917e2c0409?
import java.io.*;
import java.util.Arrays;

public class Video_019_3_StaticSpace {

    public static int MAXN = 201;
    public static int MAXM = 201;
    public static int[][] mat = new int[MAXN][MAXM];
    public static int[] arr = new int[MAXM];

    public static int n, m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));

        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            in.nextToken();
            m = (int) in.nval;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    in.nextToken();
                    mat[i][j] = (int) in.nval;
                }
            }
            out.println(maxSumSubMatrix());
        }

        out.flush();
        out.close();
        br.close();
    }

    public static int maxSumSubMatrix() {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i ++) {
            Arrays.fill(arr, 0, m, 0);
            for (int j = i; j < n; j ++) {
                for (int k = 0; k < m; k ++) {
                    arr[k] += mat[j][k];
                }
                max = Math.max(max, maxSumSubarray());
            }
        }
        return max;
    }

    public static int maxSumSubarray() {
        int max =  Integer.MIN_VALUE;
        int cur = 0;
        for (int i = 0; i < m; i ++) {
            cur += arr[i];
            max = Math.max(max, cur);
            cur = Math.max(cur, 0);
        }
        return max;
    }

}
