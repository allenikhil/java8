package com.java.test;

public class ReversDobleLinkedList {

    public static void main(String[] args){


    	// Create nodes
    	        DNode n1 = new DNode(10);
    	        DNode n2 = new DNode(20);
    	        DNode n3 = new DNode(30);
    	        DNode n4 = new DNode(40);
    	        DNode n5 = new DNode(50);

    	        // Link nodes
    	        n1.next = n2;
    	        n2.prev = n1;
    	        n2.next = n3;
    	        n3.prev = n2;
    	        n3.next = n4;
    	        n4.prev = n3;
    	        n4.next = n5;
    	        n5.prev = n4;

    	        // Tail reference
    	        DNode tail = n5;

        printReverse(tail);
        

     // Print in reverse
             System.out.println("Reverse order:");
             while (tail != null) {
                 System.out.println(tail.data);
                 tail = tail.prev;
             }

    }
    
public static void printReverse(DNode tail) {
    for (DNode cur = tail; cur != null; cur = cur.prev) {
        System.out.println(cur.data);
    }
}
}