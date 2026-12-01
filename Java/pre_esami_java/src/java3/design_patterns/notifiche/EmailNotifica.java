package java3.design_patterns.notifiche;

import java3.design_patterns.Notifica;

public class EmailNotifica implements Notifica {
    private String indirizzo;
    public EmailNotifica(String indirizzo) { this.indirizzo = indirizzo; }

    @Override
    public void notifica(int scorta) {
        System.out.printf("[EMAIL a %s] Scorta aggiornata: %d%n", indirizzo, scorta);
    }
}