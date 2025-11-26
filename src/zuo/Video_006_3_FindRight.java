package zuo;

import java.util.Arrays;

public class Video_006_3_FindRight {

    public static void main(String[] args) {
        int N = 100;
        int V = 10000;
        int testTime = 500000;

        System.out.println("Test begins:");
        for (int i = 0; i < testTime; i++) {
            int n = (int) (Math.random() * N);
            int v =  (int) (Math.random() * V);
            int num = (int) (Math.random() * V);

            int[] arr = arrayRandom(n, v);
            Arrays.sort(arr);

            if (findRight(arr, num) != brute(arr, num))
                System.out.println("Wrong!");
        }
        System.out.println("Test ends.");

    }

    // 在数组中，找 <= num 的最右位置
    public static int findRight(int[] arr, int num) {
        if  (arr == null || arr.length == 0) return -1;

        int l = -1, r = arr.length, ans = -1;
        while (l + 1 < r) {
            int m = l + ((r - l) >> 1);
            if (arr[m] <= num) {
                ans = m;
                l = m;
            } else r = m;
        }

        return ans;
    }

    public static int[] arrayRandom(int n, int v) {
        if (n == 0) return new int[] {};
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] =  (int) (Math.random() * v);
        }

        return arr;
    }
    
    public static int brute(int[] arr, int num) {
        if (arr == null || arr.length == 0) return -1;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] <= num) return i;
        }

        return -1;
    }
}
