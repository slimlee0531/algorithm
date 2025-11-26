package zuo;

import java.util.Arrays;

public class Video_006_2_FindLeft {

    public static void main(String[] args) {
        int N = 100;
        int V = 10000;
        int testTime = 500000;

        System.out.println("Test begins:");
        for (int i = 0; i < testTime; i++) {
            int n  = (int) (Math.random() * N);
            int v  = (int) (Math.random() * V);
            int num = (int)(Math.random() * V);
            int[] arr = randomArray(n, v);
            Arrays.sort(arr);

            if (findLeft(arr, num) != brute(arr, num));
        }
        System.out.println("Test ends.");

    }

    // 找到数组中 >= num 的第一个索引
    public static int findLeft(int[] arr, int num) {
        if (arr == null || arr.length == 0) return -1;

        int l = -1, r = arr.length, ans = -1;
        while (l + 1 < r) {
//            加法运算符 + 的优先级高于移位运算符 >>
            int m = l + ((r - l) >> 1); // 这样写，比下面优点：防止溢出
//            int m = l + r >> 1;
            if (arr[m] >= num) {
                ans = m;
                r = m;
            } else {
                l = m;
            }
        }

        return ans;
    }

    public static int[] randomArray(int n, int v) {
        if (n == 0) return new int[] {};

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = (int) (Math.random() * v);
        }
        return arr;
    }

    public static int brute(int[] arr, int num) {
        if (arr == null || arr.length == 0) return -1;
        for (int i : arr) {
            if (i >= num) return i;
        }
        return -1;
    }

}

