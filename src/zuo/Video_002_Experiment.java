package zuo;

import java.util.Arrays;

/**
 * 一开始有100个人
 * 在每一轮：
 * 每个人必须拿出1r给除了自己以外的其他人，给谁完全随机
 * 如果某个人在这一轮的钱数为0，那么他可以不给，但是可以接受钱
 *
 * 基尼系数越小，社会财富越均衡
 * 0.5 就意味着社会贫富差距非常大
 * 2022 世界各国平均为 0.4
 */
public class Video_002_Experiment {
    public static void main(String[] args) {
        int n = 100;
        int t = (int) 1e5;
        System.out.println("Population: " + n);
        System.out.println("Round: " + t);
        System.out.println();

        experiment(n, t);
//        System.out.println(Math.random()); 生成一个[0, 1)随机小数
        System.out.println("Test is over.");
    }

    public static void experiment(int n, int t) {
        double[] wealth = new double[n];
        Arrays.fill(wealth, 100); // 每个人兜里赛100块钱
        boolean[] hasMoney = new boolean[n];

        for (int i = 0; i < t; i ++ ) {
            Arrays.fill(hasMoney, false); // 每一轮默认大家都没钱

            // 每一轮实验统计谁有钱
            for (int j = 0; j < n; j ++ ) {
                if (wealth[j] > 0)
                    hasMoney[j] = true;
            }

            // 有钱的发钱
            for (int j = 0; j < n; j ++ ) {
                if (hasMoney[j]) {
                    int other = j;
                    do {
                        other = (int) (Math.random() * n); // 生成[0, n)的整数索引
                    } while (other == j);                   // 确保不给自己发钱
                    wealth[j] --;
                    wealth[other] ++;
                }
            }
        }

        // 排序后展示每个人的财富
        Arrays.sort(wealth);
        System.out.println("Everyone's wealth(sorted): ");
        for (int i = 0; i < n; i++) {
            System.out.print((int) wealth[i] + " ");
            if (i % 10 == 9) {
                System.out.println();
            }
        }
        System.out.println();
        System.out.println("Gini is: " + calculateGini(wealth));
    }

    public static double calculateGini(double[] wealth) {
        double sumOfAbsoluteDifferences = 0;
        double sumOfWealth = 0;
        int n = wealth.length;

        for (int i = 0; i < n; i ++ ) {
            sumOfWealth += wealth[i];
            for (int j = 0; j < n; j ++ ) {
                sumOfAbsoluteDifferences += Math.abs(wealth[i] - wealth[j]);
            }
        }

        return sumOfAbsoluteDifferences / (2 * n * sumOfWealth);
    }
}
