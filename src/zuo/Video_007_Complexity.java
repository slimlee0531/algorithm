package zuo;

public class Video_007_Complexity {

    public static void main(String[] args) {

        int N = 100000;

        System.out.println("Test 1 starts:");
        long start = System.currentTimeMillis();
        for (int i = 1; i < N; i ++) {
            for (int j = i; j < N; j += i) {
                // 复杂度为 O(N * log.N)
            }
        }
        long end = System.currentTimeMillis();
        System.out.println(" 测试1运行时间：" + (end - start));

        System.out.println("======================");

        System.out.println("Test 2 starts:");
        start = System.currentTimeMillis();
        for (int i = 1; i <= N; i ++) {
            for (int j = i; j <= N; j ++ ) {
                // 复杂度为 O(N * N)
            }
        }
        end = System.currentTimeMillis();
        System.out.println(" 测试2运行时间：" + (end - start));


    }

}
