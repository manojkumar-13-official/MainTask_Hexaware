public class Task2CategoryFixedCharge {
    public static double getFixedCharge(String category) {
        return switch (category.toLowerCase()) {
            case "domestic" -> 50.0;
            case "commercial" -> 150.0;
            case "industrial" -> 300.0;
            default -> throw new IllegalArgumentException("Unknown category: " + category);
        };
    }

    public static void main(String[] args) {
        String[] categories = {"domestic", "commercial", "industrial"};
        for (String cat : categories) {
            System.out.println("Category: " + cat + " -> Fixed Charge: ₹" + getFixedCharge(cat));
        }
    }
}