package zuo;

public class Video_009_ListReverse {

    public static void main(String[] args) {
        /**
        按值传递：
        int, long, byte, short
        char, float, double, boolean
        String
         */

        /**
        按引用传递：
        int[], 自定义类
         */
    }

    // 单链表节点
    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int x) { val = x; }

        public ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode next = null;
        ListNode pre = null;
        while (head != null) {
            next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }

        return pre;
    }

    public static class DoubleListNode {
        public int val;
        public DoubleListNode last;
        public DoubleListNode next;

        public DoubleListNode(int val) { this.val = val; }
    }

    public static DoubleListNode reverseDoubleList(DoubleListNode head) {
        if (head == null || head.next == null) return head;

        DoubleListNode pre = null;
        DoubleListNode next = head;
        while (head != null) {
            next = head.next;
            head.next = pre;
            head.last = next;
            pre = head;
            head = next;
        }

        return pre;
    }

}
