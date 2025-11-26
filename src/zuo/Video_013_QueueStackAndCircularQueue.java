package zuo;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Video_013_QueueStackAndCircularQueue {

    // 直接用java内部的实现
    // 其实内部就是双向链表，常熟操作慢
    public static class Queue1 {

        // java中的双向链表LinkedList
        // 单向链表就足够了
        public Queue<Integer> queue = new LinkedList<>();

        // 调用任何方法之前，先调用这个方法判断队列内是否为空
        public boolean isEmpty() {
            return queue.isEmpty();
        }

        // 向队列中加入val，加到尾巴
        public void offer(int val) {
            queue.offer(val);
        }

        // 从队列头拿
        public int poll() {
            return queue.poll();
        }

        // 返回队列头的元素但是不弹出
        public int peek() {
            return queue.peek();
        }

        // 返回目前队列中有几个数
        public int size() {
            return queue.size();
        }
    }

    // 实际刷题中更常见的方法
    // 如果可以确定加入操作总操作次数不超过你，可以用
    // 笔试面试会给数据量，最常用此method
    public static class Queue2 {

        public int[] queue;
        public int l;
        public int r;

        // 加入操作的总次数上限是多少，一定要明确
        public Queue2(int n) {
            queue = new int[n];
            l = 0;
            r = 0;
        }

        // 判空
        public boolean isEmpty() {
            return l == r;
        }

        public void offer(int val) {
            queue[r++] = val;
        }

        public int poll() {
            return queue[l++];
        }

        public int head() {
            return queue[l];
        }

        public int tail() {
            return queue[r - 1];
        }

        public int size() {
            return r - l;
        }

    }

    // 直接用java内部的实现
    // 其实就是动态数组，不过常数时间并不好
    public static class Stack1 {

        public Stack<Integer> stack = new Stack<>();

        public boolean isEmpty() {
            return stack.isEmpty();
        }

        public void push(int val) {
            stack.push(val);
        }

        public int pop() {
            return stack.pop();
        }

        public int peek() {
            return stack.peek();
        }

        public int size() {
            return stack.size();
        }

    }

    // 实际刷题，更常见的Stack
    public static class Stack2 {

        public int[] stack;
        public int size;

        // 同时在栈里的元素个数不会超过n
        public Stack2(int n) {
            stack = new int[n];
            size = 0;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void push(int val) {
            stack[size++] = val;
        }

        public int pop() {
            return stack[--size];
        }

        public int peek() {
            return stack[size - 1];
        }

        public int size() {
//            return stack.length;
            return size;
        }

    }

    // 设计环形队列
    class MyCircularQueue {

        public int[] queue;

        public int l, r, size, limit;

        // 同时在队列里的数字，不要超过n
        public MyCircularQueue(int n) {
            queue = new int[n];
            l = r = size = 0;
            limit = n;
        }

        public boolean enQueue(int val) {
            if (isFull()) {
                return false;
            } else {
                queue[r] = val;
                r = r == limit - 1 ? 0 : r + 1;
                size++;
                return true;
            }
        }

        public boolean deQueue() {
            if (isEmpty()) {
                return false;
            } else {
                l = l == limit - 1 ? 0 : l + 1;
                size --;
                return true;
            }
        }

        // 返回队列头部的数字
        public int Front() {
            if  (isEmpty()) {
                return -1;
            } else {
                return queue[l];
            }
        }

        public int Rear() {
            if (isEmpty()) {
                return -1;
            }  else {
                int last = r == 0 ? limit - 1 : r - 1;
                return queue[last];
            }
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == limit;
        }

    }

}
