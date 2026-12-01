package java2.exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class GestoreFileCustom implements AutoCloseable {

    private final BufferedReader reader;
    private boolean chiuso = false;

    public GestoreFileCustom(String path) throws CustomIOException {
        try {
            this.reader = new BufferedReader(new FileReader(path));
        } catch (IOException e) {
            throw new CustomIOException("Impossibile aprire il file " + path, e);
        }
    }

    public String leggiRiga() throws IOException {
        return reader.readLine();
    }

    @Override
    public void close() throws IOException {
        // idempotenza: chiamare close() più volte non deve dare problemi
        if (!chiuso) {
            reader.close();
            chiuso = true;
            System.out.println("Risorsa rilasciata correttamente.");
        }
    }

    static void main() throws IOException {
        try (GestoreFileCustom gestore = new GestoreFileCustom("./dati.txt")) {
            String riga;
            while ((riga = gestore.leggiRiga()) != null) {
                System.out.println(riga);
            }
        } // close() chiamato automaticamente qui, anche in caso di eccezione
    }
}
