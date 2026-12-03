// 1. Marker interface: has NO methods or fields; tags a class
interface Auditable {
    String getAction();
}

// 2. Functional interface: has EXACTLY ONE abstract method
@FunctionalInterface
interface MessageFormatter {
    String format(String input);
}

class AuditLog implements Auditable {
    private final String action;

    AuditLog(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }
}

class InterfaceTypesDemo {
    public static void main(String[] args) {
        AuditLog log = new AuditLog("LOGIN");
        if (log instanceof Auditable) {
            System.out.println("Auditing action: " + log.getAction());
        }

        MessageFormatter shout = s -> s.toUpperCase() + "!";
        System.out.println(shout.format("hello"));
    }
}