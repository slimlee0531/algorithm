package zuo;

// 展示填函数风格的测试方式
// 测试链接 : https://www.nowcoder.com/practice/840eee05dccd4ffd8f9433ce8085946b
public class Video_019_1_FillFunction {

    public int sumOfSubMatrix(int[][] mat, int n) {
        return maxSumSubmatrix(mat, n, n);
    }

    // 求子矩阵的最大累加和
    public static int maxSumSubmatrix(int[][] mat, int n, int m) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            // 需要的辅助数组，用于存储列累加和
            int[] arr = new int[m];
            for (int j = i; j < n; j ++) {
                for (int k = 0; k < m; k ++) {
                    arr[k] += mat[j][k];
                }
                max = Math.max(max, maxSumSubarray(arr, m));
            }
        }
        return max;
    }

    // 求子数组的最大累加和
    public static int maxSumSubarray(int[] arr, int m) {
        int max = Integer.MIN_VALUE;
        int cur = 0;
        for (int i = 0; i < m; i++) {
            cur += arr[i];
            max = Math.max(max, cur);
            cur = Math.max(cur, 0);
        }
        return max;
    }
}
