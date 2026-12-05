import java.util.*;

public class Task5RemoveResolvedTickets {
    public static void main(String[] args) {
        List<Ticket> tickets = new ArrayList<>(SampleTickets.get30Tickets());
        System.out.println("Before removing resolved: " + tickets.size() + " tickets");

        Iterator<Ticket> iterator = tickets.iterator();
        while (iterator.hasNext()) {
            Ticket t = iterator.next();
            if (t.isResolved()) {
                iterator.remove(); // Safe removal through the Iterator itself
            }
        }

        System.out.println("After removing resolved: " + tickets.size() + " open tickets");
        tickets.forEach(System.out::println);
    }
}