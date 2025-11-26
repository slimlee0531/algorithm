package zuo;

/**
 * 对于long类型
 * num & (1L << i)
 */
public class Video_003_BinarySystem {

    // 打印一个int类型的数字，32位进制
    // 左侧是高位，右侧是低位
    public static void printBinary(int a) {
        /*
         * 下面这种写法，可以改成：
         * System.out.print((a & (1 << i)) != 0 ? "1" : "0");
         * 但不可以改成：
         * System.out.print((a & (1 << i)) == 1 ? "1" : "0");
         * 因为a如果第i位有1， 那么(a & (1 << i)) 是2的i次方，而不一定是1
         * 比如，a = 0010011
         * a的第0位是1，第1位是1，第4位是1
         * (a & (1<<4)) == 16 (不是1),说明a的第4位是1状态
         */
        for (int i = 31; i >= 0; i --) {
            System.out.print((a & (1 << i)) == 0 ? "0" : "1");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 非负数
        int a = 78;
        System.out.println(a);
        printBinary(a);
        System.out.println("===a===");

        // 负数
        int b = -6;
        System.out.println(b);
        printBinary(b);
        System.out.println("===b===");

        // 直接写二进制的形式定义变量
        int c = 0b1001110;
        System.out.println(c);
        printBinary(c);
        System.out.println("===c===");

        // 直接写十六进制的形式定义变量
        // 0100 -> 4
        // 1110 -> e
        // 0x4e -> 01001110
        int d = 0x4e;
        System.out.println(d);
        printBinary(d);
        System.out.println("===d===");

        // ~ 取反数
        System.out.println("a:  " + a);
        System.out.println("~a: " + (~a));
        printBinary(a);
        printBinary(~a);

        int e = ~a + 1;
        System.out.println(e);
        printBinary(e);
        System.out.println("===e===");

        // int, long 最小值，取相反数, 绝对值，都是自己
        int f = Integer.MIN_VALUE;
        System.out.println("MIN_VALUE:");
        System.out.println(f);
        printBinary(f);
        System.out.println(-f+ "(nothing changes)"); // 无法转
        printBinary(-f );        // 无法转
        System.out.println(-f + 1);
        printBinary(-f + 1);
        System.out.println("===f===");

        // | & ^
        int g = 0b0001010;
        int h = 0b0001100;
        printBinary(g | h);
        printBinary(g & h);
        printBinary(g ^ h);
        System.out.println("===g, h===");
        System.out.println();

        System.out.println("-------Test1-----------");
        boolean test1 = returnTrue() | returnFalse();
        System.out.println("test1: " + test1);

        System.out.println("-------Test2-----------");
        boolean test2 = returnTrue() || returnFalse();  // 逻辑或，获得true后停止继续
        System.out.println("test2: " + test2);

        System.out.println("-------Test3-----------");
        boolean test3 = returnFalse() & returnTrue();
        System.out.println("test3: " + test3);

        System.out.println("-------Test4-----------");
        boolean test4 = returnFalse() && returnTrue();
        System.out.println("test4: " + test4);
        System.out.println("===|,&,||,&&===");
        System.out.println();

        // <<
        int i = 0b0011010;
        printBinary(i);
        printBinary(i << 1);
        printBinary(i << 2);
        printBinary(i << 3);
        System.out.println("===i << ===");

        // 非负数 >> >>>，效果一样
        printBinary(i);
        printBinary(i >> 2);
        printBinary(i >>> 2);
        System.out.println("====i >> >>> ===");

        // 负数 >> >>> 效果不一样
        int j = 0b11110000000000000000000000000000;
        printBinary(j);
        printBinary(j >> 2);    // 用 符号位（1）  来补前缀
        printBinary(j >>> 2);   // 用 0 来补前缀
        System.out.println("===j >> >>> ===");
        // 非负数 << 1 等于 *2
        // 非负数 << 2 等于 *4
        // 非负数 << i 等于 *2^i

        // 非负数 >> 1
        // 非负数 >> 2
        // 非负数 >> i 等于 /2^i
        // 负数不可以
    }

    public static boolean returnTrue() {
        System.out.println("The returnTrue func:");
        return true;
    }

    public static boolean returnFalse() {
        System.out.println("The returnFalse func:");
        return false;
    }
}
