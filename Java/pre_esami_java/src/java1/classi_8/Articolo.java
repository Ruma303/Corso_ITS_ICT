package java1.classi_8;
import java.util.Date;

/**
 * Creare una classe che rappresenta un articolo ed ha i seguenti attributi private:

 * - Long id
 * - String titolo
 * - String abstract
 * - String testo
 * - String autore
 * - Date data creazione
 * - Date data pubblicazione

 * Creare:
 * - i get e set public di tutti gli attributi
 * - un costruttore che inizializzi tutti gli attributi della classe
 * - un metodo conta che ritorna il numero di caratteri presenti nel testo
 * - un metodo contaPalindrome che ritorna il numero di parole palindrome presenti nel testo
 */

// Classe di test

class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Articolo articolo = new Articolo(
                1l,
                "Parole e frasi palindrome",
                "Focus",
                "Avete presente le parole  palindrome? Sono quelle parole mantengono lo tesso suono e lo stesso significato sia che si leggano normalmente, da sinistra verso destra, sia viceversa, cioè da destra verso sinistra.  Ossesso  per esempio è una parola palindroma. Narturalmente si possono costruire anche delle intere frasi palindrome : basta un po' di attenzione e creatività.  Ecco qualche esempio di frasi palindrome. Come leggerete, lo stile di alcune di esse è piuttosto... antiquato. E vorrei vedere: non è affatto facile far corrispondere suono e significato di una frase sia che la si legga normalmente, sia che la si legga nel verso opposto!",
                "Focus junior",
                new Date(),
                new Date()
        );
        System.out.println("Lettere presenti: " + articolo.conta());
        System.out.println("Parole palindrome presenti: " + articolo.contaPalindrome());
    }
}

// Classe ARTICOLO
public class Articolo {
    private Long id;
    private String titolo;
    private String abstract_;
    private String testo;
    private String autore;
    private Date dataCreazione;
    private Date dataPubblicazione;

    public Articolo(Long id, String titolo, String abstract_, String testo, String autore, Date dataCreazione, Date dataPubblicazione) {
        super();
        this.id = id;
        this.titolo = titolo;
        this.abstract_ = abstract_;
        this.testo = testo;
        this.autore = autore;
        this.dataCreazione = dataCreazione;
        this.dataPubblicazione = dataPubblicazione;
    }

    /**
     * @return the id
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return the titolo
     */
    public String getTitolo() {
        return titolo;
    }

    /**
     * @param titolo the titolo to set
     */
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    /**
     * @return the abstract_
     */
    public String getAbstract_() {
        return abstract_;
    }

    /**
     * @param abstract_ the abstract_ to set
     */
    public void setAbstract_(String abstract_) {
        this.abstract_ = abstract_;
    }

    /**
     * @return the testo
     */
    public String getTesto() {
        return testo;
    }

    /**
     * @param testo the testo to set
     */
    public void setTesto(String testo) {
        this.testo = testo;
    }

    /**
     * @return the autore
     */
    public String getAutore() {
        return autore;
    }

    /**
     * @param autore the autore to set
     */
    public void setAutore(String autore) {
        this.autore = autore;
    }

    /**
     * @return the dataCreazione
     */
    public Date getDataCreazione() {
        return dataCreazione;
    }

    /**
     * @param dataCreazione the dataCreazione to set
     */
    public void setDataCreazione(Date dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    /**
     * @return the dataPubblicazione
     */
    public Date getDataPubblicazione() {
        return dataPubblicazione;
    }

    /**
     * @param dataPubblicazione the dataPubblicazione to set
     */
    public void setDataPubblicazione(Date dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public int conta() {
        if (getTesto() != null) {
            return getTesto().length();
        }
        return 0;
    }

    public int contaPalindrome() {
        if (getTesto() != null) {
            int contatore = 0;
            String[] parole = getTesto().split(" ");

            for (String parola : parole) {
                if (isPalindroma(parola)) {
                    contatore++;
                }
            }
            return contatore;
        }
        return 0;
    }

    private boolean isPalindroma(String str1) {
        String str2 = "";

        for (int i = str1.length() - 1; i >= 0; i--) {
            str2 += str1.charAt(i); // Ricrea la stringa al contrario
        }
        System.out.printf("str1: %s e str2: %s %n", str1, str2);
        return str1.equals(str2);
    }
}

