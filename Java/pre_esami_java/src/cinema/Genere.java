package cinema;
/*
* Genere (enum): COMMEDIA («Commedia», età minima 0), DRAMMA («Drammatico», 14), HORROR
* («Horror», 18), ANIMAZIONE («Animazione», 0); i due generi e un metodo perTutti() vero se l’età minima è 0.
* */

public enum Genere {
    COMMEDIA("Commedia", 0),
    DRAMMA("Drammatico", 14),
    HORROR("Horror", 18),
    ANIMAZIONE("Animazione", 0);

    private final String genere;
    private final int minEta;

    private Genere(String genere, int minEta) {
        this.genere = genere;
        this.minEta = minEta;
    }
}
