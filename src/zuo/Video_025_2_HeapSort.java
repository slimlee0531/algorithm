package zuo;

// 堆结构和堆排序，填函数练习风格
// 测试链接 : https://leetcode.cn/problems/sort-an-array/

public class Video_025_2_HeapSort {
    public static int[] sortArray(int[] nums) {
        if (nums.length > 1) {
            heapSort1(nums); // 从顶到底建堆
        }
        return nums;
    }

    // 从顶到底建立大根堆，O(n * log n)
    // 依次弹出堆内最大值并排好序，O(n * log n)
    // 整体时间复杂度O(n * log n)
    public static void heapSort1(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n;i ++) {
            heapInsert(nums, i);
        }
        int size = n;
        while (size > 1) {
            swap(nums, 0, -- size);
            heapify(nums, 0, size);
        }
    }

    public static void heapSort2(int[] nums) {
        int size = nums.length;
        for (int i = size - 1; i >= 0; i --) {
            heapify(nums, i, size);
        }
        while (size > 1) {
            swap(nums, 0, -- size);
            heapify(nums, 0, size);
        }
    }

    public static void heapInsert(int[] nums, int i) {
        while (nums[i] > nums[(i - 1) / 2]) {
            swap(nums, i, (i - 1) / 2);
            i = i - 1 / 2;
        }
    }

    public static void heapify(int[] nums, int i, int size) {
        int l = i * 2 + 1;
        while (l < size) {
            int best = (l + 1) < size && nums[l + 1] > nums[l] ? l + 1 : l;
            best = nums[best] > nums[i] ? best : i;
            if (best == i) {
                break;
            }
            swap(nums, i, best);
            i = best;
            l = i * 2 + 1;
        }
    }

    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
