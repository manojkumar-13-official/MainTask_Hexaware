record CustomerRecord(String name, String email) {
    CustomerRecord {
        email = email == null ? "" : email.trim().toLowerCase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CustomerRecord other)) return false;
        return email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    public static void main(String[] args) {
        Customer handwritten = new Customer("MANOJ", "manoj@gmail.com");
        CustomerRecord rec = new CustomerRecord("MANOJ", "manoj@gmail.com");

        System.out.println("Handwritten toString: " + handwritten);
        System.out.println("Record toString:      " + rec);
        System.out.println("Handwritten getter:   " + handwritten);
        System.out.println("Record getter:        " + rec.name() + ", " + rec.email());
    }
}