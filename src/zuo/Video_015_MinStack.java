package zuo;

import java.util.Stack;

public class Video_015_MinStack {

    class MinStack1 {
        public Stack<Integer> data;
        public Stack<Integer> min;

        public MinStack1() {
            data = new Stack<Integer>();
            min = new Stack<Integer>();
        }

        public void push(int x) {
            data.push(x);
            if (min.isEmpty() || x <= min.peek()) {
                min.push(x);
            } else  {
                min.push(min.peek());
            }
        }
    }

    class MinStack2 {

        public final int MAXN = 8001;

        public int[] data;
        public int[] min;
        int size;

        public MinStack2() {
            data = new int[MAXN];
            min = new int[MAXN];
            size = 0;
        }

        public void push(int x) {
            data[size] = x;
            if (size == 0 || x <= min[size - 1]) {
                min[size] = x;
            } else {
                min[size] = min[size - 1];
            }
            size ++;
        }

        public void pop() {
            size--;
        }

        public int top() {
            return data[size - 1];
        }

        public int getMin() {
            return min[size - 1];
        }
    }

}
