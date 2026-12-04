public class FeeReceipt {
    private double finalFee;

    public FeeReceipt(double finalFee) {
        this.finalFee = finalFee;
    }

    @Override
    public String toString() {
        return "FeeReceipt {" + "finalFee=" + finalFee + '}';
    }
}
