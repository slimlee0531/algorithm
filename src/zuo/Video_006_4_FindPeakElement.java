package zuo;

public class Video_006_4_FindPeakElement {

    class Solution {

        public static int findPeakElement(int[] arr) {
            int n = arr.length;
            if (arr.length == 1) {
                return 0;
            }
            // 数组大于等于2，单独验证 0 位置
            if (arr[0] > arr[1]) {
                return 0;
            }
            // 单独验证 n-1 位置，是不是峰值点
            if (arr[n - 1] > arr[n - 2]) {
                return n - 1;
            }
            // 中间一定有峰值
            int l = 0, r = n - 1;
            while (l + 1 < r) {
                int m = l + ((r - l) >> 1);
                if (arr[m] > arr[m - 1] && arr[m] > arr[m + 1]) {
                    return m;
                } else if (arr[m - 1] > arr[m]) {
                    r = m;
                } else {
                    l = m;
                }
            }

            return arr[l] > arr[r] ? l : r;
        }

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 5, 6, 7, 7, 3};
        System.out.println(Solution.findPeakElement(arr));
    }


}
