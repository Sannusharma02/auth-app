package com.example.auth.auth_app_java.dsa.structures;

import java.util.ArrayList;
import java.util.List;

/**
 * Singly linked list node, same shape as the one LeetCode gives you, so you can paste solutions as-is.
 * {@link #of(int...)} and {@link #toList(ListNode)} convert to and from JSON-friendly arrays/lists.
 */
public class ListNode {

    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** Builds a list from values; an empty argument list returns {@code null} (an empty list). */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static List<Integer> toList(ListNode head) {
        List<Integer> values = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) {
            values.add(node.val);
            if (values.size() > 1_000_000) {
                throw new IllegalStateException("List is too long, or it has a cycle");
            }
        }
        return values;
    }
}
