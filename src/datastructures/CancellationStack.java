package datastructures;

import model.CancellationRecord;

/*stack built on a linked listt the last cancellation is on top*/
public class CancellationStack {

    /*hold a cancellation record and link to the node below */
    private static class Node {
        CancellationRecord data;
        Node next;

        Node(CancellationRecord data) {
            this.data =data;
            this.next =null;
        }
    }

    /*recent  cancellation */
    private Node top;
    private int size;

    /*create cancellation stack */
    public CancellationStack() {
        top =null;
        size =0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return top ==null;
    }

    /*adding new cancellation record too top at stack*/
    public void push(CancellationRecord record) {
       
        if (record == null) {
            return;
        }

        Node newNode =new Node(record);
        newNode.next =top;
        top =newNode;
        size++;
    }

    /*remove a record on top,return null if empty*/
    public CancellationRecord pop() {
        if (top == null) {
            return null;
        }
        CancellationRecord removed =top.data;
        top =top.next;
        size--;
        return removed;
    }

    /* return most recent record without removee*/
    public CancellationRecord peek() {
        if (top == null) {
            return null;

        }
        return top.data;
    }

    
    /* print all records,top to bottom, last cancellation is first*/
    public void printStack() {
        if (top == null) {
            System.out.println("There are no cancellation records.");
            return;

        }
        Node current =top;
        while (current != null) {
            System.out.println(current.data);
            current =current.next;
        }
        System.out.println("Cancellation records: " + size);
    }
}
