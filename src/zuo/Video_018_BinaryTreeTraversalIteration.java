package zuo;

import java.util.Stack;

/**
 * 不用递归，用迭代的方式实现二叉树的三序遍历
 */
public class Video_018_BinaryTreeTraversalIteration {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }

    // 先序打印所有节点，非递归版
    // 测试链接 : https://leetcode.cn/problems/binary-tree-preorder-traversal/
    public static void preOrder(TreeNode head) {
        if (head == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(head);
        while (!stack.isEmpty()) {
            head = stack.pop();
            System.out.print(head.val + " ");
            if (head.right != null) {
                stack.push(head.right);
            }
            if (head.left != null) {
                stack.push(head.left);
            }
        }
        System.out.println();
    }

    // 中序打印所有节点，非递归版
    // 测试链接 : https://leetcode.cn/problems/binary-tree-inorder-traversal/
    public static void inOrder(TreeNode head) {
        if (head == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        while (!stack.isEmpty() || head != null) {
            if (head != null) {
                stack.push(head);
                head = head.left;
            } else {
                head = stack.pop();
                System.out.print(head.val + " ");
                head = head.right;
            }
        }
        System.out.println();
    }

    // 后序打印所有节点，非递归版（1个栈）
    // 测试链接 : https://leetcode.cn/problems/binary-tree-postorder-traversal/
    public static void posOrderOneStack(TreeNode head) {
        if (head == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        stack.push(head);
        // 如果始终没有打印过节点，h就一直是头结点
        // 一旦打印过节点，h就变成打印节点
        // 之后h的含义： 上一次打印的节点
        while (!stack.isEmpty()) {
            TreeNode cur = stack.peek();
            if (cur.left != null && head != cur.left && head != cur.right) {
                // 有左树且左树没处理过
                stack.push(cur.left);
            } else if (cur.right != null && head != cur.right) {
                // 有右树且右树没处理过
                stack.push(cur.right);
            } else {
                // 左树、右树 没有 或者 都处理过了
                System.out.print(cur.val + " ");
                head = stack.pop();
            }
        }
        System.out.println();
    }

    // 后序打印所有节点，非递归版（2个栈）
    public static void posOrderTwoStacks(TreeNode head) {
        if (head == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        Stack<TreeNode> collect = new Stack<>();
        stack.push(head);
        while (!stack.isEmpty()) {
            head = stack.pop();
            collect.push(head);
            if (head.left != null) {
                stack.push(head.left);
            }
            if (head.right != null) {
                stack.push(head.right);
            }
        }
        while (!collect.isEmpty()) {
            System.out.print(collect.pop().val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        TreeNode head = new TreeNode(1);
        head.left = new TreeNode(2);
        head.right = new TreeNode(3);
        head.left.left = new TreeNode(4);
        head.left.right = new TreeNode(5);
        head.right.left = new TreeNode(6);
        head.right.right = new TreeNode(7);
        preOrder(head);
        System.out.println("先序遍历非递归版");
        /*inOrder(head);
        System.out.println("中序遍历非递归版");
        posOrderTwoStacks(head);
        System.out.println("后序遍历非递归版 - 2个栈实现");
        posOrderOneStack(head);
        System.out.println("后序遍历非递归版 - 1个栈实现");*/
    }


}
