import java.util.*;

public class Task3PriorityWorkQueue {
    public static void main(String[] args) {
        Comparator<Ticket> queueOrder = Comparator
                .comparing(Ticket::getPriority, Comparator.reverseOrder())
                .thenComparing(Ticket::getCreatedAt)
                .thenComparingInt(Ticket::getTicketNumber);

        PriorityQueue<Ticket> workQueue = new PriorityQueue<>(queueOrder);
        workQueue.addAll(SampleTickets.get30Tickets());

        System.out.println("=== Serving Tickets from PriorityQueue ===");
        int step = 1;
        while (!workQueue.isEmpty()) {
            Ticket next = workQueue.poll();
            System.out.println("Served " + step++ + ": " + next);
        }
    }
}