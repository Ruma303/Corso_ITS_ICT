package it.its.corso;

public class ScontoNonValidoException extends RuntimeException {
    public ScontoNonValidoException(String messaggio) { super(messaggio); }
}
