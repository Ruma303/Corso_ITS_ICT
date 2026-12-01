package warehouse.ui;

import warehouse.product.exceptions.NegativeValueException;
import warehouse.product.models.Prodotto;
import warehouse.product.models.ProdottoDigitale;
import warehouse.product.models.ProdottoFisico;

class DebugTest {
    public static void main(String[] args) {
        Prodotto p = new Prodotto();
        System.out.println(p.getCodice()); // null
        System.out.println(p.getPrezzoFinale()); // 0.0
        System.out.println(p.getCodice() + " costa " + p.getPrezzoFinale());

        try {
            p.setPrezzo(-749.99);
        } catch (NegativeValueException ne) {
            System.err.println(ne);
            // Opzionale
            System.err.println("Il prezzo verrà azzerato");
            p.setPrezzo(0.00);
        }
        p.setDescrizione("Ayo");
        System.out.println(p);

        Prodotto p1 = new Prodotto("1", 323, "prodotto 1");
        Prodotto p2 = new Prodotto("2", 353, "prodotto 2");
        Prodotto p3 = new Prodotto("3", 90.0, "prodotto 3");

        Prodotto[] prodotti = {p, p1, p2, p3};
        for (Prodotto o : prodotti) System.out.println(o);

        System.out.println("Ci sono : " + Prodotto.getQuantiProdotti() + " prodotti!");

        // Sottoclassi
        Prodotto p4 = new ProdottoFisico("4", 45.23, "prodotto modificato", 60.02);
        Prodotto p8 = new ProdottoFisico("8", 103.2, "prodotto fisico 8", 20);
        System.out.println(p4);

        // Polimorfismo
        Prodotto p5 = new ProdottoDigitale("5", 90.0, "prodotto 5", true);
        Prodotto p6 = new ProdottoDigitale("6", 41.0, "prodotto 6", true);
        Prodotto p7 = new ProdottoDigitale("7", 27.0, "prodotto 7", false);

        // Array Polimorfico con Upcasting implicito delle varie istanze
        Prodotto[] prods = {p1, p2, p3, p4, p5, p6, p7, p8};

        for (Prodotto item : prods) {
            // Entrambi p4 e p5 hanno metodi di IProdotto
            System.out.println(item.getDescrizione()); // Metodo in comune dalla superclasse

            // Metodi specifici delle sottoclassi
            if (item instanceof ProdottoFisico) // Senza istanziare ProdottoFisico serve il casting esplicito
                // Downcasting esplicito
                System.out.println("\t- " + ((ProdottoFisico) item).getPesoKg());
            // Sintassi di pattern matching
            if (item instanceof ProdottoDigitale itD) // Sintassi che istanzia la sottoclasse
                System.out.println("\t- " + itD.isDisponibile());
        }

        System.out.println("\nDebug prezzi");
        for (Prodotto item : prods) {
            // ? Modificare tutti i prodotti digitali con uno sconto del 15%
            if (item instanceof ProdottoDigitale) {
                item.setSconto(15);
            }
            // ? Impostare l'iva al 10% per tutti i prodotti digitali
            if (item instanceof ProdottoDigitale) {
                item.setIva(10);
            }
            System.out.print("[" + item.getClass().getSimpleName() + "] ");
            item.debugPrezzi();
        }
    }
}
