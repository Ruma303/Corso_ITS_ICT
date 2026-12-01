package java2.oop.relations;


/**
 * Entita Utente legata da un'associazione bidirezionale 1-a-1 con ContoCorrente.
 */
public class Utente {

    private Long id;
    private String firstname;
    private String lastname;
    private ContoCorrente contoCorrente;

    public Utente() {
    }

    public Utente(Long id, String firstname, String lastname) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public ContoCorrente getContoCorrente() {
        return contoCorrente;
    }

    /**
     * Imposta il conto corrente associato mantenendo la coerenza bidirezionale.
     */
    public void setContoCorrente(ContoCorrente contoCorrente) {
        if (this.contoCorrente == contoCorrente) {
            return;
        }
        ContoCorrente vecchioConto = this.contoCorrente;
        this.contoCorrente = contoCorrente;

        if (vecchioConto != null && vecchioConto.getUtente() == this) {
            vecchioConto.setUtente(null);
        }
        if (contoCorrente != null && contoCorrente.getUtente() != this) {
            contoCorrente.setUtente(this);
        }
    }
}
