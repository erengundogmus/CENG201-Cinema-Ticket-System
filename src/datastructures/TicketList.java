package datastructures;

import model.Ticket;

/*singly linked list that keeps the active ticket reservations */
public class TicketList {

    private static class Node {
        Ticket data;
        Node next;
        
        Node(Ticket data) {
            
            this.data =data;
            this.next =null;
        
        }
    }

    private Node head;
    private Node tail;
    private int size;

    /* it creates empty ticket list*/
    public TicketList() {
        head =null;
        tail =null;
        size =0;
    }

    /*number of tickets are in the list */
    public int size() {
        return size;
    }

    /* check if the list empty*/
    public boolean isEmpty() {
        return head == null;
    }

    /*add new ticket end of the list*/

    public void addTicket(Ticket t) {
        
        if (t == null) {
            return;
        }
        
        Node newNode = new Node(t);
        if (head == null) {
            head =newNode;
            tail =newNode;
        } else {
            tail.next =newNode;
            tail =newNode;
        }
        size++;
    }

    /*search list by ticket id then return the ticket or null*/
    
    public Ticket findTicket(int id) {
        
        Node current = head;
        while (current != null) {
            if (current.data.getTicketId() ==  id) {
                return current.data;
            }
            current = current.next;
        
        }
        return null;
    }

    /*remove ticket and return it return null if ticket doesn't exists */
    public Ticket removeTicket(int id) {
        if (head ==  null) {
            return null;
        }

        if (head.data.getTicketId() == id) {
            Ticket removed = head.data;
            head = head.next;
            if (head == null) {
                tail =null;
            }
            size--;
            return removed;
        }

        Node previous = head;
        Node current = head.next;
        
        while (current != null) {
            if (current.data.getTicketId() == id) {
                previous.next = current.next;
                if (current == tail) {
                    tail =previous;
                }
                size--;
                return current.data;
            }
            previous =current;
            current =current.next;
        }
        return null;
    }

    /*prints all tickets in list */
    public void printList() {
        if (head == null) {
            System.out.println("There are no active reservation.");
            return;
        }
        Node current =head;
        while (current != null) {
            System.out.println(current.data);
            current =current.next;
        }
        System.out.println("Total reservations: " + size);
    }

    /* returns the first ticket for given movie,returns null if there is no ticket exists*/
    public Ticket findTicketByMovie(String movieName) {
        Node current =head;
        while (current != null) {
            if (current.data.getMovieName().equals(movieName)) {
                return current.data;
            }
            current =current.next;
        }
        return null;
    }
}
