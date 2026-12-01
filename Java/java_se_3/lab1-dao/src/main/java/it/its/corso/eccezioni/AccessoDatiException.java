package it.its.corso.eccezioni;

import java.sql.SQLException;

/** Eccezione di dominio, unchecked: chi usa il DAO non deve conoscere java.sql. */
public class AccessoDatiException extends SQLException {
    public AccessoDatiException(String messaggio, Throwable causa) { super(messaggio, causa); }
    public AccessoDatiException(String messaggio) { super(messaggio); }
}
