package warehouse.product.exceptions;

public class NegativeValueException extends RuntimeException {
    public NegativeValueException() {
         super("[NegativeValueException] Il numero non può essere negativo");
    }
    public NegativeValueException(String message) {
        super(message);
    }
}
