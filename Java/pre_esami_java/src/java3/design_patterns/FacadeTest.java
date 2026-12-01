package java3.design_patterns;

import java3.models.Cliente;

public class FacadeTest {
    public static void main(String[] args) {
        Negozio negozio = new Negozio();
        Cliente cliente = new Cliente("Mario", "Rossi");

        IProdotto laptop = new Nuovo(Prodotto.builder().nome("Laptop").prezzo(1200).build());
        PaymentStrategy carta = PaymentStrategyFactory.create("credit", "1234-5678", cliente, 2000.0);

        negozio.acquista(laptop, 1, carta);
    }

    static class Negozio {
        private final Magazzino magazzino = Magazzino.getMagazzino(10);

        public void acquista(IProdotto prodotto, int quantita, PaymentStrategy pagamento) {
            magazzino.preleva(quantita);           // Observer: notifica automaticamente
            double totale = prodotto.prezzoFinale() * quantita;
            pagamento.pay(totale);                 // Strategy
            System.out.println("Acquisto completato: " + prodotto.nome());
        }
    }
}
