CENG201 – Cinema Ticket and Seat Management System

A console-based cinema management system written in Java. The core data
structures are implemented from scratch, without java.util's LinkedList,
Queue or Stack:

Linked List: active ticket reservations
Queue: customers waiting for an available seat
Stack: cancelled ticket records (LIFO)
Sorting: tickets ordered by show time

The code is in the src folder. The model folder has the Ticket, SeatRequest and CancellationRecord classes. The datastructures folder has TicketList, SeatQueue and CancellationStack, and all three are built with linked nodes. The system folder has CinemaSystem, which uses these three structures together and sorts the tickets by show time with insertion sort.

Task 1 is in TicketList, Task 2 is in SeatQueue, Task 3 is in CancellationStack and Task 4 is in CinemaSystem. Main.java runs the test scenarios of all four tasks one after another.

To run the project in VS Code, open the project folder, open src/Main.java and click Run. To run it from a terminal, go to the project folder and use these two commands:
javac -d bin -sourcepath src src/Main.java
java -cp bin Main

There is also an interactive console menu in src/CinemaApp.java as an extra feature. It lets the user add and cancel tickets, add customers to the waiting queue, process the next waiting customer, see the whole system state and sort the tickets by show time. To start it, open src/CinemaApp.java and click Run, or use these commands:
javac -d bin -sourcepath src src/CinemaApp.java
java -cp bin CinemaApp
