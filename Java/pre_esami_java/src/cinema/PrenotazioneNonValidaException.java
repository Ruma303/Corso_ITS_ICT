package cinema;

// PrenotazioneNonValidaException: unchecked, con un costruttore che riceve il messaggio.

public class PrenotazioneNonValidaException extends RuntimeException {
    public PrenotazioneNonValidaException(String message) {
        super(message);
    }
}
