package warehouse.product.exceptions;

public class FileException extends RuntimeException {
    public FileException() {
       super("[FileException] File non trovato");
    }
    public FileException(String message) {
        super(message);
    }
    public FileException(String message, Throwable cause) {
        super(message, cause);
    }
}
