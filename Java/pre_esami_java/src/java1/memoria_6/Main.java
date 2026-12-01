package java1.memoria_6;

public class Main {



    static void azzeraPrimo(int[] valori) {
        valori[0] = 0; // modifica l'array puntato
    }

    static void main(String[] args) {


        int[] x = {1, 2, 3};
        int[] y = x;
        y[0] = 99;
        System.out.println(x[0]); // 99


        try {
            String codice = null;
            System.out.println(codice.length());
        } catch (NullPointerException no) {
            System.err.println("Ti ho detto di no");
        }

        // Passaggi di riferimenti ad array

        azzeraPrimo(x);
        System.out.println(x[0]);  // 0
        System.out.println(y[0]); // 0

        // String pool e interning
        // Uguaglianza degli indirizzi di memoria ==
        String a = "Java";
        String b = "Java";
        String c = new String("Java"); // Nuovo oggetto con nuovo indirizzo di memoria

        System.out.println(a == b); // true = stesso indirizzo di memoria
        System.out.println(a == c); // false = indirizzi differenti
        c = a.intern();
        System.out.println(a == c); // true = ora c punta al valore di a

        // Uguaglianza sui valori con .equals()
        System.out.println(c.equals(a)); // Vede il valore "Java" che è lo stesso

        // Metodi delle stringhe
        System.out.println(a.charAt(2));
        System.out.println(a.contains("v"));
        System.out.println(a.startsWith("v"));
        System.out.println(a.endsWith("a"));

        // Autoboxing e Unboxing
        double d = 0.00d;

        Double d1 = null;
        Boolean z = null;

        Double d2 = Double.valueOf(d); // Autoboxing da primitivo a Wrapper
        double d3 = d2.doubleValue(); // Unboxing da Wrapper a primitivo

        // Assicurarsi durante l'unboxing che il valore non sia null o andrà in errore
        boolean z1 = true;
        if (z == null) {
            z1 = false;
        } else {
           z.booleanValue();
        }
        System.out.println(z1);
    }
}
