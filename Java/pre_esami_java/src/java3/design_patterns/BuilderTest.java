package java3.design_patterns;

import java.util.ArrayList;
import java.util.List;

public class BuilderTest {
    static void main(String[] args) {
        List<Prodotto> prodotti = new ArrayList<>();

        Prodotto p1 = Prodotto.builder().nome("Laptop").prezzo(1500).build();
        Prodotto p2 = Prodotto.builder().nome("Occhiali da sole").prezzo(130.99).build();
        Prodotto p3 = Prodotto.builder().nome("Cuscino").prezzo(11.99).build();

        prodotti.addAll(List.of(p1, p2, p3));

        prodotti.stream().forEach(System.out::println);
    }
}

class Prodotto implements IProdotto {
    private final String nome;
    private final double prezzo;

    private Prodotto(String nome, double prezzo) {
        if (prezzo < 0) throw new IllegalArgumentException("Prezzo non valido");
        this.nome = nome;
        this.prezzo = prezzo;
    }

    // * Builder pattern
    public static Builder builder() { return new Builder(); }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public double prezzoFinale() {
        return prezzo;
    }

    @Override
    public int mesiGaranzia() {
        return 24;
    }

    public static class Builder {
        private String nome;
        private double prezzo;

        private Builder() {}

        public Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder prezzo(double prezzo) {
            if (prezzo < 0) throw new IllegalArgumentException("Prezzo non valido");
            this.prezzo = prezzo;
            return this;
        }

        public Prodotto build() {
            return new Prodotto(nome, prezzo);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [nome=" + nome + ", prezzo=" + prezzo + "]";
    }
}
