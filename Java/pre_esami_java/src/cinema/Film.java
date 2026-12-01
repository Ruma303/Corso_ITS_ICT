package cinema;

import java.util.Objects;

/*
* Film: codice, titolo, genere, durata in minuti, prezzo e posti liberi.
* Il costruttore rifiuta un prezzo negativo.
* Due film sono lo stesso film se hanno lo stesso codice;
* L’ordine naturale è per titolo.
* Il metodo prenota(int posti) lancia l’eccezione se i posti non sono positivi o non bastano, altrimenti li scala.
* Un toString() leggibile.
* */
public class Film implements Comparable<Film> {
    private String codice, titolo;
    private Genere genere;
    private Integer durata, posti;
    private Double prezzo;

    public Film(String codice, String titolo, Genere genere, Integer durata, Integer posti, Double prezzo) {
        if (prezzo < 0) {
            throw new IllegalArgumentException("Prezzo negativo non valido");
        }
        this.codice = codice;
        this.titolo = titolo;
        this.genere = genere;
        this.durata = durata;
        this.posti = posti;
        this.prezzo = prezzo;
    }

    public void prenota(int postiDaPrenotare) {
        if (posti == 0) {throw new IllegalArgumentException("Questo film non ha posti disponibili");}
        if (postiDaPrenotare < 0) {throw new IllegalArgumentException("Non puoi prenotare un numero negativo di posti");}
        if (postiDaPrenotare > posti) {throw new IllegalArgumentException("Non puoi prenotare con un numero di posti superiori a quelli disponibili");}
       this.setPosti(posti - postiDaPrenotare);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return this.getCodice() == film.getCodice();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getCodice());
    }

    @Override
    public int compareTo(Film altroFilm) {
        return this.getTitolo().compareTo(altroFilm.getTitolo());
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Film{");
        sb.append("codice='").append(codice).append('\'');
        sb.append(", titolo='").append(titolo).append('\'');
        sb.append(", genere=").append(genere);
        sb.append(", durata=").append(durata);
        sb.append(", posti=").append(posti);
        sb.append(", prezzo=").append(prezzo);
        sb.append('}');
        return sb.toString();
    }

    // Getters e Setters

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public Integer getDurata() {
        return durata;
    }

    public void setDurata(Integer durata) {
        this.durata = durata;
    }

    public Integer getPosti() {
        return posti;
    }

    public void setPosti(Integer posti) {
        this.posti = posti;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }
}
