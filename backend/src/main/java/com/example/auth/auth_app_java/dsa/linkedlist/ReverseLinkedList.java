package com.example.auth.auth_app_java.dsa.linkedlist;

import com.example.auth.auth_app_java.dsa.core.Difficulty;
import com.example.auth.auth_app_java.dsa.core.Inputs;
import com.example.auth.auth_app_java.dsa.core.Problem;
import com.example.auth.auth_app_java.dsa.core.ProblemInfo;
import com.example.auth.auth_app_java.dsa.core.Topic;
import com.example.auth.auth_app_java.dsa.structures.ListNode;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ReverseLinkedList implements Problem {

    private static final ProblemInfo INFO = ProblemInfo.of("reverse-linked-list", 206, "Reverse Linked List", Difficulty.EASY)
            .topics(Topic.LINKED_LIST)
            .description("Reverse a singly linked list and return the new head. Input and output are shown as arrays.")
            .complexity("O(n)", "O(1)")
            .example(Map.of("head", List.of(1, 2, 3, 4, 5)), List.of(5, 4, 3, 2, 1))
            .build();

    /** Solution: walk the list once and point every node at the one before it. */
    public ListNode reverseList(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    @Override
    public ProblemInfo info() {
        return INFO;
    }

    /** Adapter: array in, list out, so the API never has to know about ListNode. */
    @Override
    public Object run(Map<String, Object> input) {
        ListNode head = ListNode.of(Inputs.intArray(input, "head"));
        return ListNode.toList(reverseList(head));
    }
}
