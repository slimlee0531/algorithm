package zuo;

import java.util.Arrays;

public class Video_004_SelectBubbleInsert {
    public static void main(String[] args) {
        int[] arr = {1, 5, 9, 22, 3, 4};
        System.out.println(Arrays.toString(arr));

        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    // 数组中交换i和j
    public static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    /**
     * 选择排序：每一轮挑最小的到前面来， 越往后排序数越少
     * @param arr
     */
    public static void selectionSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int minIdx, i = 0; i < arr.length - 1; i ++ ) {
            minIdx = i;
            for (int j = i + 1; j < arr.length; j ++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Validator检测出的错误
            swap(arr, i, minIdx);
        }
    }

    /**
     * 冒泡排序：每一轮将大的推到后面，
     * @param arr
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int end = arr.length - 1; end > 0; end --) {
            for (int i = 0; i < end; i++) {
                if (arr[i] > arr[i + 1]) {
                    swap(arr, i, i + 1);
                }
            }
        }
    }

    // 插入排序
    public static void insertionSort(int[] arr) {
        if (arr == null || arr.length < 2) return;

        for (int i = 1; i < arr.length; i ++) {
            for (int j = i - 1; j >= 0 && arr[j] > arr[j + 1]; j --) {
                swap(arr, j, j + 1);
            }
        }
    }
}
