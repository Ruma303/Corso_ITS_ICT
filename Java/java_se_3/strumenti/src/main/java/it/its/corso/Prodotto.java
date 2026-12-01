package it.its.corso;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class Prodotto implements Comparable<Prodotto> {
    @JsonProperty("nome_prodotto")
    private String nome;
    private String codice;
    private double prezzo;
    private int quantita;

    public Prodotto() { // Utile a Jackson per creare l'oggetto
    }

    public Prodotto(String codice, String nome, double prezzo, int quantita) {
        this.codice = codice;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    @JsonIgnore
    public double getTotaleRiga() {
        return prezzo * quantita;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d x %.2f", codice, nome, quantita, prezzo);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    @Override
    public int compareTo(Prodotto o) {
        return Objects.compare(this.prezzo, o.prezzo, Double::compare);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Prodotto p = (Prodotto) o;
        return p.getCodice().equals(((Prodotto) o).getCodice());
    }
}
