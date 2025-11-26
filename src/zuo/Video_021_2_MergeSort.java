package zuo;

// 归并排序，填函数练习风格
// 测试链接 : https://leetcode.cn/problems/sort-an-array/

public class Video_021_2_MergeSort {
    public int[] sortArray(int[] nums) {
        if (nums.length > 1) {
            mergeSort(nums);
        }
        return nums;
    }

    public static int n;
    public static int MAXN = (int) 5e4 + 10;
    public static int[] help = new int[MAXN];

    public static void mergeSort(int[] arr) {
        n = arr.length;
        sort(arr, 0, n - 1);
//        sort2(arr);
    }

    public static void sort(int[] arr, int l, int r) {
        if (l == r) return;

        int m = l + r >> 1;
        sort(arr, l, m);
        sort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    public static void sort2(int[] arr) {
        n = arr.length;

        for (int l, m, r, step = 1; step < n; step <<= 1) {
            l = 0;
            while (l < n) {
                m = l + step - 1;
                if (m >= n) break;
                r = Math.min(l + (step << 1) - 1, n - 1);
                merge(arr, l, m, r);
                l = r + 1;
            }
        }
    }

    public static void merge(int[] arr, int l, int m, int r) {
        int i = l;
        int a = l;
        int b = m + 1;
        while (a <= m && b <= r)
            help[i ++] = arr[a] <= arr[b] ? arr[a ++] : arr[b ++];
        while (a <= m)
            help[i ++] = arr[a ++];
        while (b <= r)
            help[i ++] = arr[b ++];

        for (i = l; i <= r; i ++)
            arr[i] = help[i];
    }
}
