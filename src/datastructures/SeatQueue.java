package datastructures;

import model.SeatRequest;

public class SeatQueue {

    /*hold a seat request and link it to next node*/
    private static class Node {
        SeatRequest data;
        Node next;

        Node(SeatRequest data) {
            this.data =data;
            this.next =null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    /* create empty seat queue*/
    public SeatQueue() {
        front =null;
        rear =null;
        size =0;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
