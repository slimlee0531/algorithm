package zuo;

public class Video_010_MergeTwoLists {

    public static void main(String[] args) {

    }

    class Solution {

        public static ListNode mergeTwoLists(ListNode head1, ListNode head2) {
            if (head1 == null || head2 == null) {
                return head1 == null ? head2 : head1;
            }

            ListNode head = head1.val <= head2.val ? head1 : head2;
            ListNode cur1 = head.next;  // 小头节点的下一个节点
            ListNode cur2 = head == head1 ? head2 : head1; // 另一个链表的头结点
            ListNode pre = head;
            while (cur1 != null && cur2 != null) {
                if (cur1.val <= cur2.val) {
                    pre.next = cur1;
                    cur1 = cur1.next;
                } else  {
                    pre.next = cur2;
                    cur2 = cur2.next;
                }
                pre = pre.next;
            }
            pre.next = cur1 != null ? cur1 : cur2;
            return head;
        }

        public static class ListNode {
            int val;
            ListNode next;
            ListNode(int x) { val = x; }
        }
    }

}
