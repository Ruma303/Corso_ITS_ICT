package java3.design_patterns;

import java.util.List;

// * Component (interfaccia comune)
interface IProdotto {
    String nome();

    double prezzoFinale();

    int mesiGaranzia();
}

// * Concrete Component (l'oggetto "base", senza decorazioni)
class ProdottoBase implements IProdotto {
    private final String nome;
    private final double prezzo;

    ProdottoBase(String nome, double prezzo) {
        if (prezzo < 0) throw new IllegalArgumentException("Prezzo non valido");
        this.nome = nome;
        this.prezzo = prezzo;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [nome=" + nome + ", prezzo=" + prezzo + "]";
    }

    // * Metodi dell'interfaccia IProdotto
    public String nome() {
        return nome;
    }

    public double prezzoFinale() {
        return prezzo;
    }

    public int mesiGaranzia() {
        return 24;
    } // garanzia standard di default
}

// * Decorator astratto: implementa l'interfaccia e "avvolge" un altro IProdotto
abstract class ProdottoDecorator implements IProdotto {
    protected final IProdotto wrapped; // il prodotto decorato, non il dato grezzo

    protected ProdottoDecorator(IProdotto wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + wrapped.toString() + ")";
    }

    // di default, delega tutto all'oggetto avvolto
    public String nome() {
        return wrapped.nome();
    }

    public double prezzoFinale() {
        return wrapped.prezzoFinale();
    }

    public int mesiGaranzia() {
        return wrapped.mesiGaranzia();
    }
}

// * Concrete Decorators: ognuno ridefinisce SOLO ciò che cambia
class Nuovo extends ProdottoDecorator {
    Nuovo(IProdotto wrapped) {
        super(wrapped);
    }

    @Override
    public double prezzoFinale() {
        return wrapped.prezzoFinale() * 1.22; // +22% sul prezzo di chi avvolge
    }
}

class Usato extends ProdottoDecorator {
    Usato(IProdotto wrapped) {
        super(wrapped);
    }

    @Override
    public double prezzoFinale() {
        return wrapped.prezzoFinale() * 0.7;
    }

    @Override
    public int mesiGaranzia() {
        return 0;
    }
}

class Ricondizionato extends ProdottoDecorator {
    Ricondizionato(IProdotto wrapped) {
        super(wrapped);
    }

    @Override
    public double prezzoFinale() {
        return wrapped.prezzoFinale() * 0.85;
    }

    @Override
    public int mesiGaranzia() {
        return 12;
    }
}

public class DecoratorTesting {

    static void debug() {
        System.out.println("\n=== Inizio debug ===\n");
        List<IProdotto> catalogo = List.of(
            new Nuovo(new ProdottoBase("Laptop", 1200.0)),
            new Usato(new ProdottoBase("Occhiali", 130.99)),
            new Nuovo(new Usato(new ProdottoBase("Cuscino", 11.99)))
        );

        catalogo.forEach(p ->
            System.out.printf("[%s] %s: %.2f€ (garanzia %d mesi)%n", p.getClass().getSimpleName(), p.nome(), p.prezzoFinale(), p.mesiGaranzia())
        );
        System.out.println("\n=== Fine debug ===\n");
    }

    static void testErrato() {
        System.out.println("\n=== Inizio test errato ===\n");
        try {
            ProdottoBase invalido = new ProdottoBase("Prodotto Rotto", -50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Errore atteso: " + e.getMessage());
        } finally {
            System.out.println("\n=== Fine test errato ===\n");
        }
    }

    public static void main(String[] args) {
        debug();
        testErrato();

        System.out.println("\n=== Test nel main ===\n");
        ProdottoBase base = new ProdottoBase("iPhone 12", 400.0);

        // Test 1: un solo decoratore
        IProdotto nuovo = new Nuovo(base);
        System.out.println(nuovo);
        System.out.println(nuovo.nome() + ": " + nuovo.prezzoFinale() + "€, garanzia " + nuovo.mesiGaranzia() + " mesi");
        // atteso: 488.0€, 24 mesi

        // Test 2: Usato puro, senza IVA
        IProdotto usato = new Usato(base);
        System.out.println(usato.nome() + ": " + usato.prezzoFinale() + "€, garanzia " + usato.mesiGaranzia() + " mesi");
        // atteso: 280.0€, 0 mesi

        // Test 3: combinazione — Usato + IVA (l'IVA si applica DOPO lo sconto)
        IProdotto usatoConIva = new Nuovo(new Usato(base));
        System.out.println(usatoConIva.nome() + ": " + usatoConIva.prezzoFinale() + "€, garanzia " + usatoConIva.mesiGaranzia() + " mesi");
        // atteso: 400*0.7=280, poi 280*1.22=341.6€, garanzia 0 mesi

        // Test 4: ordine inverso — IVA applicata PRIMA, poi sconto Usato
        IProdotto ivaConUsato = new Usato(new Nuovo(base));
        System.out.println(ivaConUsato.nome() + ": " + ivaConUsato.prezzoFinale() + "€, garanzia " + ivaConUsato.mesiGaranzia() + " mesi");
        // atteso: 400*1.22=488, poi 488*0.7=341.6€ — stesso prezzo qui (moltiplicazioni commutative),
        // ma la garanzia resta 0 mesi perché Usato è l'ultimo strato applicato

        // Test 5: tre decoratori combinati
        IProdotto ricondizionatoConIva = new Nuovo(new Ricondizionato(base));
        System.out.println(ricondizionatoConIva.prezzoFinale() + "€, garanzia " + ricondizionatoConIva.mesiGaranzia() + " mesi");
        // atteso: 400*0.85=340, poi 340*1.22=414.8€, garanzia 12 mesi

        System.out.println("\n=== Fine test ===\n");
    }
}