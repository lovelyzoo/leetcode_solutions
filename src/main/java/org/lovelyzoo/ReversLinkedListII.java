package org.lovelyzoo;

// 92. Reverse Linked List II
public class ReversLinkedListII {
    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (left == right) {
            return head;
        }

        ListNode dummyHead = new ListNode(600, head);

        ListNode previous = dummyHead;
        for (int i = 0; i < left - 1; i++) {
            previous = previous.next;
        }

        ListNode end = previous.next;

        ListNode begin = previous.next;
        ListNode prior = previous.next;

        for (int i = left; i < right; i++) {
            ListNode next = begin.next;
            begin.next = prior;

            prior = begin;
            begin = next;
        }

        previous.next = begin;
        end.next = begin.next;
        begin.next = prior;

        return dummyHead.next;
    }
}
