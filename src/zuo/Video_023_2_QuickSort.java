package zuo;

// 随机快速排序，填函数练习风格
// 测试链接 : https://leetcode.cn/problems/sort-an-array/

public class Video_023_2_QuickSort {

    public static int[] sortArray(int[] nums) {
        if (nums.length > 1) {
            quickSort(nums, 0, nums.length - 1);
        }
        return nums;
    }

    // 随机快速排序经典版（不推荐）
    private static void quickSort(int[] nums, int l, int r) {
        if (l >= r) return;

        int x = nums[l + (int) (Math.random() * (r - l + 1))];
        int mid = partition1(nums, l, r, x);
        quickSort(nums, l, mid - 1);
        quickSort(nums, mid + 1, r);
    }

    public static int partition1(int[] nums, int l, int r, int x) {
        int a = l, xi = 0;
        for (int i = l; i <= r; i++) {
            if (nums[i] <= x) {
                swap(nums, a, i);
                if (nums[a] == x) {
                    xi = a;
                }
                a ++;
            }
        }
        swap(nums, xi, a - 1);
        return a - 1;
    }

    public static void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    public static void quickSort2(int[] arr, int l, int r) {
        if (l >= r) return;

        int x = arr[l + (int) (Math.random() * (r - l + 1))];
        partition2(arr, l, r, x);
        int left = first;
        int right = last;
        quickSort2(arr, l, left - 1);
        quickSort2(arr, right + 1, r);
    }

    public static int first, last;

    public static void partition2(int[] arr, int l, int r, int x) {
        first = l;
        last = r;
        int i = l;
        while (i <= last) {
            if (arr[i] == x) {
                i ++;
            } else if (arr[i] < x) {
                swap(arr, i ++, first ++);
            } else {
                swap(arr, i, last --);
            }
        }
    }

}
