import java.util.*;

public class Task2SortTickets {
    public static void main(String[] args) {
        List<Ticket> tickets = new ArrayList<>(SampleTickets.get30Tickets());

        Comparator<Ticket> byPriorityDescThenTimeThenNumber = Comparator
                .comparing(Ticket::getPriority, Comparator.reverseOrder())
                .thenComparing(Ticket::getCreatedAt)
                .thenComparingInt(Ticket::getTicketNumber);

        tickets.sort(byPriorityDescThenTimeThenNumber);

        System.out.println("=== Sorted Tickets (Priority DESC, CreatedAt ASC, Ticket# ASC) ===");
        tickets.forEach(System.out::println);
    }
}