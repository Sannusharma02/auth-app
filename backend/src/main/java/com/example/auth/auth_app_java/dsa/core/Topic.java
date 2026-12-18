package com.example.auth.auth_app_java.dsa.core;

/** Topic tags. {@link #label()} is the text a UI can show. Add new ones as you need them. */
public enum Topic {
    ARRAYS("Arrays"),
    STRINGS("Strings"),
    HASHING("Hashing"),
    TWO_POINTERS("Two Pointers"),
    SLIDING_WINDOW("Sliding Window"),
    STACK("Stack"),
    QUEUE("Queue"),
    LINKED_LIST("Linked List"),
    BINARY_SEARCH("Binary Search"),
    SORTING("Sorting"),
    RECURSION("Recursion"),
    DYNAMIC_PROGRAMMING("Dynamic Programming"),
    GREEDY("Greedy"),
    TREES("Trees"),
    GRAPHS("Graphs"),
    HEAP("Heap"),
    MATH("Math"),
    BIT_MANIPULATION("Bit Manipulation");

    private final String label;

    Topic(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
