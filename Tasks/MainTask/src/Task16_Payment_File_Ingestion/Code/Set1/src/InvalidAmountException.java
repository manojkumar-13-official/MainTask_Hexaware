class InvalidAmountException extends Exception {

    public InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidAmountException(String message) {
        super(message);
    }
}