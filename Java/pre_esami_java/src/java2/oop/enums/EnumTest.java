package java2.oop.enums;

enum Day {MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY}

enum Taglia {EXTRASMALL, SMALL, MEDIUM, LARGE, EXTRALARGE}

enum Direzione {NORD, EST, SUD, OVEST}

public class EnumTest {
    public static void main(String[] args) {

        // Metodi nativi di Enum<T>
        System.out.println(Day.MONDAY.name()); // Restituisce nome letterale della costante
        System.out.println(Day.FRIDAY.ordinal()); // Restituisce la posizione (indice) della costante
        System.out.println(Day.valueOf("SUNDAY")); // converte una stringa nel valore enum corrispondente

        System.out.println("\nTutti i giorni:");
        for (Day d : Day.values()) {
            System.out.println(d.ordinal() + ". " + d.name() + " tipo: " + dayType(d)); // Restituisce un array con tutti i valori dichiarati nell’enumerazione,
            // identico di `toString()`.
        }

        System.out.println();
        comparing();

        System.out.println();
        confrontoOrdinale();

        System.out.println();
        confrontoNominale();
    }

    // Esempio switch expression
    public static String dayType(Day day) {
        return switch (day) {
            case MONDAY -> "Inizio della settimana";
            case FRIDAY -> "Quasi fine settimana";
            case SATURDAY, SUNDAY -> "È weekend";
            default -> "Giorno intra-settimanale";
        };
    }

    // Confronti
    public static void comparing() {
        Day oggi = Day.MONDAY;
        Day pianificato = Day.MONDAY;
        Day scaduto = null;

        // Confronto di identità e uguaglianza tramite l'operatore == (consigliato e sicuro)
        if (oggi == pianificato) {
            System.out.println("I giorni coincidono.");
        }

        // Il confronto con null tramite == previene le NullPointerException
        if (scaduto == Day.MONDAY) {
            System.out.println("Questa branca non viene eseguita.");
        } else {
            System.out.println("Controllo null gestito correttamente in modo sicuro.");
        }

        // L'utilizzo di equals() è identico a == ma richiede controlli preliminari sul null
        if (oggi.equals(pianificato)) {
            System.out.println("Il metodo equals() restituisce true per via dell'implementazione final.");
        }
    }

    // Confronti di posizione: ordinale
    public static void confrontoOrdinale() {
        Taglia media = Taglia.MEDIUM;
        int ord = media.ordinal(); // 2
        int pos = media.compareTo(Taglia.LARGE); // -1

        System.out.println("Indice ordinale: " + ord);
        System.out.println("Risultato compareTo con LARGE: " + pos);
        if (pos < 0) {
            System.out.printf("Taglia %s viene prima rispetto a %s%n", media.name(), Taglia.LARGE.name());
        } else if (pos > 0) {
            System.out.printf("Taglia %s viene dopo rispetto a %s%n", media.name(), Taglia.LARGE.name());
        } else {
            // Stesso elemento
            System.out.printf("Taglia %s ha la stessa posizione di %s%n", media.name(), Taglia.LARGE.name());
        }
    }

    public static void confrontoNominale() {
        Direzione d1 = Direzione.NORD;
        Direzione d2 = Direzione.EST;

        System.out.println("Ordinal di NORD: " + d1.ordinal()); // 0
        System.out.println("Ordinal di EST: " + d2.ordinal());   // 1
        System.out.println("Confronto compareTo tra NORD ed EST: " + d1.compareTo(d2)); // -1
    }
}