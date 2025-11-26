package zuo;

import static zuo.Video_004_SelectBubbleInsert.*;

public class Video_005_Validator {

    public static void main(String[] args) {
        // 关乎数组长度
        int N = 100;
        // 关乎数组数据的最大值
        int V = 1000;
        int testTimes = 50000;
        System.out.println("测试开始");

        for (int i = 0; i < testTimes; i++) {
            // 长度在[0, N - 1]
            int n = (int) (Math.random() * N);

            // 产生一个长度为n， 最大值为V的数组
            int[] arr = randomArray(n, V);
            int[] arr1 = copyArray(arr);
            int[] arr2 = copyArray(arr);
            int[] arr3 = copyArray(arr);

            selectionSort(arr1);
            bubbleSort(arr2);
            insertionSort(arr3);
            if (!sameArray(arr1, arr2) || !sameArray(arr1, arr3)) {
                System.out.println("出错了");
            }

        }
        System.out.println("测试结束");
    }

    public static int[] randomArray(int N, int V) {
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = (int) (Math.random() * V) + 1;
        }
        return arr;
    }

    public static int[] copyArray(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = arr[i];
        }
        return ans;
    }

    public static boolean sameArray(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

}
