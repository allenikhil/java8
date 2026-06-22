package com.java.test;

import java.util.Stack;

public class ReverseList {

	// Function to reverse the linked list
    static Node reverseList(Node head){
        if (head == null || head.next == null)
            return head;

        // Reverse the rest of the list
        Node revHead = reverseList(head.next);

        // Make the current head the last node
        head.next.next = head;

        // Update the next of current head to NULL
        head.next = null;

        // Return the new head of the reversed list
        return revHead;
    }

    static void printList(Node curr){
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args){

        // Create a hard-coded linked list:
        // 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        printReverse(head);
        printReverseWithStack(head);
        
        head = reverseList(head);
        printList(head);
        
        
    }
    

public static void printReverse(Node head) {
    if (head == null) return;
    printReverse(head.next);
    System.out.println(head.data);
}



public static void printReverseWithStack(Node head) {
    Stack<Integer> st = new Stack<>();
    for (Node cur = head; cur != null; cur = cur.next) {
        st.push(cur.data);
    }
    while (!st.isEmpty()) {
        System.out.println(st.pop());
    }

}
}