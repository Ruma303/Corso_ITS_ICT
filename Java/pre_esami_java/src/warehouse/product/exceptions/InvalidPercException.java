package warehouse.product.exceptions;

public class InvalidPercException extends RuntimeException {
    public InvalidPercException() {
        super("[InvalidPercException] La percentuale di sconto dev'essere un double tra 0 e 100 esclusi");
    }
    public InvalidPercException(String message) {
        super(message);
    }
}
