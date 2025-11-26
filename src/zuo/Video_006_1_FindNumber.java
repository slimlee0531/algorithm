package zuo;

import java.util.Arrays;

public class Video_006_1_FindNumber {

    public static void main(String[] args) {
        int N = 100;
        int V = 1000;
        int testTime = 500000;

        System.out.println("Test begins:");
        for (int i = 0; i < testTime; i++) {
            // The length is "n"
            int n = (int) (Math.random() * N);
            int[] arr = randomArray(n, V);
            Arrays.sort(arr);
            // num is a random number in [0, N]
            int num = (int) (Math.random() * N);
            if (right(arr, num) != exist(arr, num)) {
                System.out.println("Wrong!");
            }
        }
        System.out.println("Test ends.");
    }

    // Absolutely right method
    public static boolean right(int[] arr, int num) {
        for (int a : arr) {
            if (a == num) {
                return true;
            }
        }
        return false;
    }

    public static boolean exist(int[] arr, int num) {
        if (arr == null) {
            return false;
        }

        // The validator told me only this way is right:  The l must be -1
        int l = -1, r = arr.length;
        while (l + 1 < r) {
            int m = l + r >> 1;
            if (arr[m] == num) {
                return true;
            } else if (arr[m] < num) {
                l = m;
            } else {
                r = m;
            }
        }

        return false;
    }

    public static int[] randomArray(int N, int V) {
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = (int) (Math.random() * V);
        }
        return arr;
    }
}
