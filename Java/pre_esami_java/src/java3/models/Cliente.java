package java3.models;

public class Cliente {

    private String nome;
    public String cognome;
    private static int clienti = 0;

    public Cliente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        clienti++;
    }

    public String getNome() {
        return nome;
    }

    public String getFullName() {
        return nome + " " + cognome;
    }

    public static int getClienti() {
        return clienti;
    }
}