import java.util.Optional;

// Bad practice: Optional as field and parameter, plus isPresent() + get()
class BadAward {
    private Optional<String> donor;

    BadAward(Optional<String> donor) {
        this.donor = donor;
    }

    String showDonor(Optional<String> name) {
        if (name.isPresent()) {
            return "Donor: " + name.get().toUpperCase();
        }
        return "Donor: None";
    }

    Optional<String> getDonor() {
        return donor;
    }
}

// Good practice: plain field/parameter, Optional return value, safe pipeline
class GoodAward {
    private final String donor;

    GoodAward(String donor) {
        this.donor = donor;
    }

    Optional<String> getDonor() {
        return Optional.ofNullable(donor);
    }

    static String showDonor(String name) {
        return Optional.ofNullable(name)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(s -> "Donor: " + s.toUpperCase())
                .orElse("Donor: None");
    }
}

public class Task5OptionalMisuse {
    public static void main(String[] args) {
        BadAward bad = new BadAward(Optional.of("City Lions"));
        System.out.println(bad.showDonor(bad.getDonor()));
        System.out.println(bad.showDonor(Optional.empty()));

        GoodAward good = new GoodAward("City Lions");
        System.out.println(GoodAward.showDonor(good.getDonor().orElse(null)));
        System.out.println(GoodAward.showDonor(null));
    }
}