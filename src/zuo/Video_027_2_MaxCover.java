package zuo;

// 最多线段重合问题
// 测试链接 : https://www.nowcoder.com/practice/1ae8d0b6bb4e4bcdbf64ec491f63fc37
// 时间复杂度 : O(n log n)

import java.io.*;
import java.util.Arrays;

public class Video_027_2_MaxCover {

    public static int MAXN = 10001;                 // 最大线段数
    public static int[][] line = new int[MAXN][2];  // 存储线段起点和终点
    public static int n;                            // 实际线段数量

    public static int[] heap = new int[MAXN];       // 小根堆，存储线段终点
    public static int size;                         // 堆当前大小

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));

        while (in.nextToken() != StreamTokenizer.TT_EOF) {
            n = (int) in.nval;
            for (int i = 0; i < n; i++) {
                in.nextToken();
                line[i][0] = (int) in.nval; // 线段起点
                in.nextToken();
                line[i][1] = (int) in.nval; // 线段终点
            }
            out.println(compute());         // 计算并输出结果
        }
        out.flush();
        out.close();
        br.close();
    }

    public static int compute() {
        // 堆的清空
        size = 0;

        // 所有的线段，根据开始位置排序，结束位置无所谓
        Arrays.sort(line, 0, n, (a, b) -> a[0] - b[0]);
        int ans = 0;
        for (int i = 0; i < n; i++) {
            // 移除所有终点 <= 当前线段起点的线段
            while (size > 0 && heap[0] <= line[i][0]) {
                pop();
            }
            // 将当前线段终点加入堆
            add(line[i][1]);
            // 更新最大重叠数
            ans = Math.max(ans, size);
        }
        return ans;
    }

    public static void add(int x) {
        heap[size] = x;
        int i = size ++;
        // 向上调整堆
        while (heap[i] < heap[(i - 1) / 2]) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    public static void pop() {
        swap(0, -- size); // 将堆顶与最后一个元素交换
        int i = 0, l = 1;
        // 向下调整堆
        while (l < size) {
            int best = l + 1 < size && heap[l + 1] < heap[l] ? l + 1 : l;
            best = heap[best] < heap[i] ? best : i;
            if (best == i) {
                break;
            }
            swap(i, best);
            i = best;
            l = i * 2 + 1;
        }
    }

    public static void swap(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

}
/*
思路大白话：
    1. 处理好输入输出，开始写 compute() 函数
    2. compute 函数开始时 size=0 清空，可有可无；
        之后线段排序（根据线段起点大小），这时每到新线段，
        只需要比较前面的线段中有多少终点大于自己的起点就够了（因为新线段的起点一定>=之前线段的起点）
    3. 具体实现：
        ①移除堆中不合格的（前面存的线段终点 <= 新线段起点的）
        ②新线段的终点入堆
        ③比较每个线段对应堆的最大 size，返回 ans
    4. pop函数
        ①堆的弹出操作，让 heap 最小与末尾节点交互，size-- 相当于弹出了
        ②while 向下调整：找出父节点 i,左儿子 l,右儿子 (l+1)
            第一遍 best兄弟对比，第二遍父子对比
            若不是父节点最符合：交换，重新赋值 i, l
    5. add函数
        ①先加入节点到 heap末尾，向上调整
        ②while 循环比较自己和父节点
 */