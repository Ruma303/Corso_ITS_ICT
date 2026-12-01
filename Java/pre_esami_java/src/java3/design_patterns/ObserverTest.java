package java3.design_patterns;

import java.util.LinkedList;
import java.util.List;

// * Subject
class Magazzino {
    private static Magazzino ISTANZA;
    private int scorta;
    private List<Notifica> notifyList = new LinkedList<>();

    private Magazzino() {
        this.scorta = 0;
    }

    private Magazzino(int scortaIniziale) {
        this.scorta = scortaIniziale;
    }

    public static Magazzino getMagazzino() {
        if (ISTANZA == null) return new Magazzino();
        return ISTANZA;
    }

    public static Magazzino getMagazzino(int scortaIniziale) {
        if (ISTANZA == null) {
            ISTANZA = new Magazzino(scortaIniziale);
        }
        return ISTANZA;
    }

    void register(Notifica n) {
        notifyList.add(n);
    }

    void unregister(Notifica n) {
        notifyList.remove(n);
    }

    void preleva(int quantita) {
        if (quantita > scorta) throw new IllegalArgumentException("Scorte insufficienti");
        scorta -= quantita;
        for (Notifica n : notifyList) {
            n.notifica(scorta);
        }
    }

    public int scorta() {
        return scorta;
    }
}

// * Concrete Observer
class MetodoNotifica implements Notifica {
    private String nome;

    MetodoNotifica(String nome) {
        this.nome = nome;
    }

    @Override
    public void notifica(int scorta) {
        System.out.printf("Notifica tramite [%s] scorta = %d%n", nome, scorta);
    }
}

public class ObserverTest {
    public static void main(String[] args) {
        Magazzino magazzino = Magazzino.getMagazzino(10);
        System.out.println("Scorta attuale: " + magazzino.scorta());

        Notifica email = NotificaFactory.create("email", "mario.rossi@example.com");
        Notifica sms = NotificaFactory.create("sms", "+39 333 1234567");
        Notifica social = NotificaFactory.create("social", "magazzino_ufficiale");

        magazzino.register(email);
        magazzino.register(sms);
        magazzino.register(social);

        magazzino.preleva(3); // notifica tutti e tre
        System.out.println("Scorta attuale: " + magazzino.scorta());

        magazzino.unregister(sms); // SMS non ascolta più

        magazzino.preleva(2); // notifica solo Email e Social
        System.out.println("Scorta attuale: " + magazzino.scorta());
    }
}
