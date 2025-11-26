package zuo;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Queue;

// 合并K个有序链表
// 测试链接：https://www.nowcoder.com/practice/65cfde9e5b9b4cf2b6bafa5f3ef33fa6
public class Video_027_1_MergeSortedLists {

    public static class ListNode {
        public int val;
        public ListNode next;
    }

    public static ListNode mergeKLists(ArrayList<ListNode> lists) {
        // 小根堆
        Queue<ListNode> heap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode head : lists) {
            // 遍历所有的头
            if (head != null) {
                heap.add(head);
            }
        }
        if (heap.isEmpty()) return null;

        // 先弹出一个节点，做总头部
        ListNode head = heap.poll();
        ListNode pre = head;
        ListNode cur = null;

        // 添加刚弹出来的下一个结点
        if (pre.next != null) {
            heap.add(pre.next);
        }
        while (!heap.isEmpty()) {
            cur = heap.poll();
            if (cur.next != null) {
                heap.add(cur.next);
            }
            pre.next = cur;
            pre = cur;
        }
        return head;
    }

}
