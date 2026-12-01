package it.its.corso.entity;

import java.math.BigDecimal;

/** Entity: rappresenta una riga della tabella prodotto. Nessuna logica di accesso ai dati. */
public class Prodotto {

    private int id;
    private String codice, nome;
    private BigDecimal prezzo;
    private int giacenza;
    private Integer categoriaId;

    public Prodotto() { }

    public Prodotto(String codice, String nome, BigDecimal prezzo, int giacenza, Integer categoriaId) {
        this.codice = codice; this.nome = nome; this.prezzo = prezzo;
        this.giacenza = giacenza; this.categoriaId = categoriaId;
    }

    public int getId()                    { return id; }
    public void setId(int id)             { this.id = id; }
    public String getCodice()             { return codice; }
    public void setCodice(String c)       { this.codice = c; }
    public String getNome()               { return nome; }
    public void setNome(String n)         { this.nome = n; }
    public BigDecimal getPrezzo()         { return prezzo; }
    public void setPrezzo(BigDecimal p)   { this.prezzo = p; }
    public int getGiacenza()              { return giacenza; }
    public void setGiacenza(int g)        { this.giacenza = g; }
    public Integer getCategoriaId()       { return categoriaId; }
    public void setCategoriaId(Integer c) { this.categoriaId = c; }

    @Override public String toString() {
        return String.format("#%-3d %-6s %-22s %9s  giacenza %4d", id, codice, nome, prezzo, giacenza);
    }
}
