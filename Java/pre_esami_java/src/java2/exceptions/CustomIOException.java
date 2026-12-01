package java2.exceptions;

import java.io.IOException;

public class CustomIOException extends IOException {
    public CustomIOException(String message) {
        super(String.format("[CustomIOException]: %s", message));
    }
    public CustomIOException(String message, Throwable cause) {
        super(String.format("[CustomIOException]: %s caused by %s", message, cause), cause);
    }
}
