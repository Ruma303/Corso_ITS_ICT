package java2.io_managing;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class CSV {
    static void main(String[] args) {
        Path file = Path.of("dati", "vendite.csv");

        try {
            Files.createDirectories(Path.of("dati"));
        } catch (NoSuchFileException nof) {
            System.err.printf("%n[%s]: %s%n", nof.getClass().getSimpleName(), nof.getMessage());
        } catch (IOException err) {
            System.err.printf("%n[%s]: %s%n", err.getClass().getSimpleName(), err.getMessage());
            err.printStackTrace();
        }
    }
}
