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

    /*adds new request to rear of queue */
    public void enqueue(SeatRequest request) {
        if (request == null) {
            return;
        }
        Node newNode = new Node(request);
        if (rear == null) {
            front =newNode;
            rear =newNode;
        } else {
            rear.next =newNode;
            rear =newNode;
        }
        size++;
    }


    /* removea and returns the first request*/
    public SeatRequest dequeue() {
        if (front == null) {
            return null;
        }
        SeatRequest first = front.data;
        front = front.next;
        if (front == null) {
            rear =null;
        }

        size--;
        return first;
    }

    /*How many requests are in queue*/
    public int size() {
        return size;
    }

    /*printing all waiting requests from queue*/
    public void printQueue() {
        if (front == null) {
            System.out.println("There are no waiting requests.");
            return;
        }
        Node current =front;
        int position =1;
        while (current != null) {
            System.out.println(position + ". " + current.data);
            current =current.next;
            position++;
        }
        System.out.println("Waiting requests: " + size);
    }
}
