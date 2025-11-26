package zuo;

// 无序数组中第K大的元素
// 测试链接 : https://leetcode.cn/problems/kth-largest-element-in-an-array/
public class Video_024_RandomizedSelect {

    // 随机选择算法，时间复杂度 O(n)
    public static int findKthLargest(int[] nums, int k) {
        return randomizedSelect(nums, nums.length - k);
    }

    // 如果arr排序的话，在 i 位置的数字是什么？
    public static int randomizedSelect(int[] nums, int i) {
        int ans = 0;
        for (int l = 0, r = nums.length - 1; l <= r; ) {
            int x = nums[l + (int) (Math.random() * (r - l + 1))];
            partition(nums, l, r, x);
            // 因为左右两侧只需要走一侧
            // 所以不需要临时变量记录全局的 first last
            if (i < first) {
                r = first - 1;
            } else if (i > last) {
                l = last + 1;
            } else {
                ans = nums[i];
                break;
            }
        }
        return ans;
    }

    public static int first, last;

    public static void partition(int[] nums, int l, int r, int x) {
        first = l;
        last = r;
        int i = l;
        while (i <= last) {
            if (nums[i] == x) {
                i ++;
            } else if (nums[i] < x) {
                swap(nums, first ++, i ++);
            } else {
                swap(nums, i, last --);
            }
        }
    }

    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
