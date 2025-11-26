package zuo;

public class Video_011_AddTwoNumbers {

    public static void main(String[] args) {

    }

    class Solution {
        public static ListNode addTwoNumbers(ListNode h1, ListNode h2) {
            ListNode ans = null, cur = null;
            int carry = 0;
            for (int sum, val; h1 != null || h2 != null; h1 = h1 == null ? null : h1.next, h2 = h2 == null ? null : h2.next) {
                sum = (h1 == null ? 0 : h1.val) + (h2 == null ? 0 : h2.val) + carry;
                val = sum % 10;
                carry = sum / 10;
                if (ans == null) {
                    ans = new ListNode(val);
                    cur = ans;
                } else {
                    cur.next = new ListNode(val);
                    cur = cur.next;
                }
            }
            if (carry > 0) {
                cur.next = new ListNode(carry);
            }
            return ans;
        }

        public static class ListNode {
            int val;
            ListNode next;
            ListNode(int v) {val = v;}
        }
    }

}
