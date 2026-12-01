package java2.comparators;

import java2.oop.models.Cliente;

import java.util.Comparator;

public class OrdinaPerNome implements Comparator<Cliente> {
    @Override
    public int compare(Cliente o1, Cliente o2) {
        // Confronta prima il nome
        int nomeComparing = o1.getNome().compareTo(o2.getNome());

        // Se i nomi non sono uguali, ritorna la comparazione
        if (nomeComparing != 0) {
            return nomeComparing;
        }

        // Se i nomi sono uguali, confronta il cognome (o qualsiasi altro campo)
        return o1.getCognome().compareTo(o2.getCognome());
    }
}
