package java2.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TestCustomException {

    static void classicTryCatchHandling() throws CustomIOException {
        FileReader f1 = null;
        try {
            f1 = new FileReader("not/exist.txt");
            // Lettura
        } catch (FileNotFoundException e) {
            throw new CustomIOException(e.getMessage(), e);
        }
    }

    static void tryWithResources() throws IOException {
        try (FileReader f1 = new FileReader("not/exist.txt");) {
            // Lettura
        } catch (FileNotFoundException e) {
            throw new CustomIOException(e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        try {
            // classicTryCatchHandling();
            tryWithResources();
        } catch (CustomIOException e) {
            System.err.println(e.getCause() + "\n");
            System.err.println(e.getMessage() + "\n");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
