import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Customer {
    private final String name;
    private final String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer other)) return false;
        return Objects.equals(this.email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return "name = " + name + ", email = " + email;
    }

    public static void main(String[] args) {
        Set<Customer> customers = new HashSet<>();
        customers.add(new Customer("Manoj", "manoj@gmail.com "));
        customers.add(new Customer("Varun", "varun@gmail.com"));
        customers.add(new Customer("Karan", "karan@gmail.com"));

        System.out.println("Size: " + customers.size());
        for(Customer customer:customers){
            System.out.println(customer.toString());
        }
    }
}