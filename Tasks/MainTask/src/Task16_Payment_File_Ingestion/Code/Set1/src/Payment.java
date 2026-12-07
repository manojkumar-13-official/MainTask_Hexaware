public class Payment {
    String paymentId;
    String mode;
    String status;
    String errorType;
    double amount;

    public Payment() {
    }

    public Payment(String paymentId, String mode, String status, String errorType, double amount) {
        this.paymentId = paymentId;
        this.mode = mode;
        this.status = status;
        this.errorType = errorType;
        this.amount = amount;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorType() {
        return errorType;
    }

    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
