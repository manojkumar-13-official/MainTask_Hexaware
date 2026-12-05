import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SampleTickets {
    public static List<Ticket> get30Tickets() {
        List<Ticket> list = new ArrayList<>();
        LocalDateTime base = LocalDateTime.of(2026, 12, 5, 9, 0);

        // 30 tickets (includes duplicates by same user + summary, varied priorities, times, categories, and resolved status)
        list.add(new Ticket(1,  "Alice",   "Network",  "VPN drops frequently",         4, base.plusMinutes(1),  false));
        list.add(new Ticket(2,  "Bob",     "Billing",  "Invoice shows wrong tax",      3, base.plusMinutes(3),  true));
        list.add(new Ticket(3,  "Alice",   "Network",  "VPN drops frequently",         4, base.plusMinutes(5),  false)); // Duplicate of #1
        list.add(new Ticket(4,  "Charlie", "Access",   "Need admin access to repo",    2, base.plusMinutes(7),  true));
        list.add(new Ticket(5,  "Diana",   "Hardware", "Laptop battery drains fast",   2, base.plusMinutes(9),  false));
        list.add(new Ticket(6,  "Evan",    "Network",  "Wi-Fi slow on 3rd floor",     3, base.plusMinutes(11), false));
        list.add(new Ticket(7,  "Bob",     "Billing",  "Invoice shows wrong tax",      3, base.plusMinutes(13), true));  // Duplicate of #2
        list.add(new Ticket(8,  "Fiona",   "Software", "IDE crashes on startup",       4, base.plusMinutes(15), false));
        list.add(new Ticket(9,  "George",  "Access",   "Account locked after resets",  5, base.plusMinutes(17), false));
        list.add(new Ticket(10, "Hannah",  "Billing",  "Refund pending for 10 days",   3, base.plusMinutes(19), true));
        list.add(new Ticket(11, "Charlie", "Access",   "Need admin access to repo",    2, base.plusMinutes(21), false)); // Duplicate of #4
        list.add(new Ticket(12, "Ian",     "Hardware", "External monitor no signal",   3, base.plusMinutes(23), false));
        list.add(new Ticket(13, "Alice",   "Software", "Email client not syncing",     4, base.plusMinutes(25), false));
        list.add(new Ticket(14, "Julia",   "Network",  "Cannot reach internal portal", 5, base.plusMinutes(27), false));
        list.add(new Ticket(15, "Kevin",   "Software", "Export to CSV fails",          2, base.plusMinutes(29), true));
        list.add(new Ticket(16, "Diana",   "Hardware", "Laptop battery drains fast",   2, base.plusMinutes(31), false)); // Duplicate of #5
        list.add(new Ticket(17, "Liam",    "Access",   "SSO login timeout error",      4, base.plusMinutes(33), false));
        list.add(new Ticket(18, "Mia",     "Billing",  "Update company address",       1, base.plusMinutes(35), true));
        list.add(new Ticket(19, "Noah",    "Network",  "Packet loss during call",      4, base.plusMinutes(37), false));
        list.add(new Ticket(20, "Olivia",  "Software", "Report chart labels overlap",  1, base.plusMinutes(39), false));
        list.add(new Ticket(21, "George",  "Access",   "Account locked after resets",  5, base.plusMinutes(41), false)); // Duplicate of #9
        list.add(new Ticket(22, "Paul",    "Hardware", "Docking station USB dead",     2, base.plusMinutes(43), true));
        list.add(new Ticket(23, "Quinn",   "Billing",  "Duplicate charge on card",     5, base.plusMinutes(45), false));
        list.add(new Ticket(24, "Rachel",  "Software", "Search filter ignores dates",  3, base.plusMinutes(47), false));
        list.add(new Ticket(25, "Sam",     "Network",  "DNS resolution slow",          3, base.plusMinutes(49), true));
        list.add(new Ticket(26, "Fiona",   "Software", "IDE crashes on startup",       4, base.plusMinutes(51), false)); // Duplicate of #8
        list.add(new Ticket(27, "Tina",    "Access",   "Requesting DB read role",      2, base.plusMinutes(53), false));
        list.add(new Ticket(28, "Uma",     "Hardware", "Keyboard spacebar sticking",   1, base.plusMinutes(55), true));
        list.add(new Ticket(29, "Victor",  "Billing",  "Need copy of last receipt",    1, base.plusMinutes(57), false));
        list.add(new Ticket(30, "Wendy",   "Network",  "Firewall blocks staging API",  4, base.plusMinutes(59), false));

        return list;
    }
}
