import java.util.Arrays;

class StringDemo {

    public static String maskPhone(String phone) {
        if (phone == null || phone.length() < 4) return "****";
        String digits = phone.trim();
        return "*".repeat(digits.length() - 4) + digits.substring(digits.length() - 4);
    }

    public static void main(String[] args) {
        System.out.println("Trimmed: " + "   Hello Java   ".trim());
        System.out.println("Lower:   " + "  JaVa PrOgRaMmInG ".toLowerCase());
        System.out.println("Name:    " + Arrays.toString("  Ada   Lovelace  ".split("\\s+")));
        System.out.println("Phone:   " + maskPhone("9876543210"));

        String s1 = "hello";
        s1.toUpperCase();
        System.out.println("Still lowercase: " + s1);

        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");

        System.out.println("pool1 == pool2:   " + (str1 == str2));
        System.out.println("pool1 == str3: " + (str1 == str3));
        System.out.println("pool1.equals(str3): " + str1.equals(str3));
    }
}