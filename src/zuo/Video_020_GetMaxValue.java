package zuo;

/**
 * T(n) = a * T(n / b) + O(n ^ c)
 * a. log(b, a)  < c  复杂度：O(n ^ c)
 * b. log(b, a)  > c  复杂度：O(n ^ log(b, a))
 * c. log(b, a) == c  复杂度：O(n ^ c * log n)
 */
public class Video_020_GetMaxValue {

    public static void main(String[] args){
        int arr[] = {1, 2, 7, 4, 6, 8, 1, 5};
        System.out.println("Max: " + maxValue(arr));
    }

    public static int maxValue(int[] arr){
        return f(arr, 0, arr.length - 1);
    }

    public static int f(int[] arr, int l, int r){
        if(l == r){
            return arr[l];
        }
        int m = l + r >> 1;
        int lMax = f(arr, l, m);
        int rMax = f(arr, m + 1, r);
        return Math.max(lMax, rMax);
    }

}
