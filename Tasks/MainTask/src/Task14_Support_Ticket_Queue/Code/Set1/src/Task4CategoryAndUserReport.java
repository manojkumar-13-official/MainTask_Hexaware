import java.util.*;

public class Task4CategoryAndUserReport {
    public static void main(String[] args) {
        List<Ticket> tickets = SampleTickets.get30Tickets();

        Map<String, Integer> byCategoryHash = new HashMap<>();
        Map<String, Integer> byCategoryTree = new TreeMap<>();

        Map<String, Integer> byUserHash = new HashMap<>();
        Map<String, Integer> byUserTree = new TreeMap<>();

        for (Ticket t : tickets) {
            byCategoryHash.merge(t.getCategory(), 1, Integer::sum);
            byCategoryTree.merge(t.getCategory(), 1, Integer::sum);

            byUserHash.merge(t.getUser(), 1, Integer::sum);
            byUserTree.merge(t.getUser(), 1, Integer::sum);
        }

        System.out.println("--- Category Counts (HashMap - unpredictable order) ---");
        System.out.println(byCategoryHash);

        System.out.println("--- Category Counts (TreeMap - alphabetical A-Z order) ---");
        System.out.println(byCategoryTree);

        System.out.println("--- User Counts (HashMap - unpredictable order) ---");
        System.out.println(byUserHash);

        System.out.println("--- User Counts (TreeMap - alphabetical A-Z order) ---");
        System.out.println(byUserTree);
    }
}