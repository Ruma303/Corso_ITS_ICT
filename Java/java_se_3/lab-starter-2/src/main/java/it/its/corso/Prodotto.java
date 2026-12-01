package it.its.corso;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.NoSuchElementException;

public class Prodotto {

    private String codice;

    @JsonProperty("nome_prodotto")        // nel JSON si chiamera' cosi'
    private String nome;

    private double prezzo;
    private int quantita;

    public Prodotto() { }                 // Jackson ha bisogno del costruttore vuoto

    public Prodotto(String codice, String nome, double prezzo, int quantita) {
        this.codice = codice; this.nome = nome;
        this.prezzo = prezzo; this.quantita = quantita;
    }

    public String getCodice()   { return codice; }
    public String getNome()     { return nome; }
    public double getPrezzo()   { return prezzo; }
    public int    getQuantita() { return quantita; }

    public void setCodice(String codice)     {
        if (codice == null) throw new NoSuchElementException("Codice nullo");
        if  (codice.isEmpty()) throw new NoSuchElementException("Codice nullo");
        this.codice = codice;
    }
    public void setNome(String nome)         { this.nome = nome; }
    public void setPrezzo(double prezzo)     { this.prezzo = prezzo; }
    public void setQuantita(int quantita)    { this.quantita = quantita; }

    @JsonIgnore                           // calcolato: non finisce nel JSON
    public double getTotaleRiga() { return prezzo * quantita; }

    @Override public String toString() {
        return String.format("%s %s %d x %.2f", codice, nome, quantita, prezzo);
    }
}
