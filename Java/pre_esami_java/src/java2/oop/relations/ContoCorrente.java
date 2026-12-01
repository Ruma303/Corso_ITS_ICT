package java2.oop.relations;


/**
 * Entita ContoCorrente legata da un'associazione bidirezionale 1-a-1 con Utente.
 */
public class ContoCorrente {

    private String iban;
    private Utente utente;

    public ContoCorrente() {
    }

    public ContoCorrente(String iban) {
        this.iban = iban;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public Utente getUtente() {
        return utente;
    }

    /**
     * Imposta l'utente associato gestendo la sincronizzazione del riferimento incrociato.
     */
    public void setUtente(Utente utente) {
        if (this.utente == utente) {
            return;
        }
        Utente vecchioUtente = this.utente;
        this.utente = utente;

        if (vecchioUtente != null && vecchioUtente.getContoCorrente() == this) {
            vecchioUtente.setContoCorrente(null);
        }
        if (utente != null && utente.getContoCorrente() != this) {
            utente.setContoCorrente(this);
        }
    }
}
