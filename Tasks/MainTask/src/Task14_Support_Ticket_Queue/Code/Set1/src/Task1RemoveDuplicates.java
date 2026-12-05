import java.util.*;

public class Task1RemoveDuplicates {

    // Helper class so LinkedHashSet treats same (user + summary) as equal
    static class TicketKey {
        final Ticket ticket;
        final String user;
        final String summary;

        TicketKey(Ticket ticket) {
            this.ticket = ticket;
            this.user = ticket.getUser().toLowerCase();
            this.summary = ticket.getSummary().toLowerCase();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof TicketKey)) return false;
            TicketKey other = (TicketKey) o;
            return Objects.equals(user, other.user) && Objects.equals(summary, other.summary);
        }

        @Override
        public int hashCode() {
            return Objects.hash(user, summary);
        }
    }

    public static void main(String[] args) {
        List<Ticket> rawTickets = SampleTickets.get30Tickets();
        Set<TicketKey> seen = new LinkedHashSet<>();

        // LinkedHashSet ignores later items with the same equals/hashCode, keeping the earliest one
        for (Ticket t : rawTickets) {
            seen.add(new TicketKey(t));
        }

        List<Ticket> uniqueTickets = new ArrayList<>();
        for (TicketKey key : seen) {
            uniqueTickets.add(key.ticket);
        }

        System.out.println("Original count: " + rawTickets.size());
        System.out.println("After removing duplicates: " + uniqueTickets.size());
        uniqueTickets.forEach(System.out::println);
    }
}