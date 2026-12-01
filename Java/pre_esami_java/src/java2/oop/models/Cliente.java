package java2.oop.models;

import java.util.Comparator;
import java.util.List;

public class Cliente {

    private final String nome;
    private final String cognome;
    private Integer anno;

    public Integer getAnno() {
        return anno;
    }

    public void setAnno(Integer anno) {
        this.anno = anno;
    }


    public Cliente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.anno = null;
    }

    public Cliente(String nome, String cognome, Integer anno) {
        this(nome, cognome);
        if (anno != null && anno > 0) {
            this.anno = anno;
        } else {
            throw new IllegalArgumentException("L'anno deve ser positivo");
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    @Override
    public String toString() {
        return "Cliente{" + "nome=" + nome + ", cognome=" + cognome + ", anno=" + anno + '}';
    }

    // Esempio di Comparator interni alla classe
    public static void ordinaPerEta(List<Cliente> clienti) {
        // Classe anonima interna
        clienti.sort(new Comparator<Cliente>() {
            @Override
            public int compare(Cliente c1, Cliente c2) {
                return Integer.compare(c1.getAnno(), c2.getAnno());
            }
        });
    }

    // Esempio con Lambda e Method reference
    public static void ordinaEtaDiscendente(List<Cliente> clienti) {
        clienti.sort(Comparator.comparing(Cliente::getAnno).reversed());
    }

    // Eseguire override di equals e hashCode coerentemente ai Comparator / Comparable
}