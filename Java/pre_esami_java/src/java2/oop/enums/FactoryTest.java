package java2.oop.enums;

public class FactoryTest {
    public static void main(String[] args) {
        // Utilizzo del factory method di istanza
        Spedizione s1 = GiornoSettimana.DOMENICA.creaSpedizione(25.50);
        Spedizione s2 = GiornoSettimana.LUNEDI.creaSpedizione(8.99);

        System.out.println(s1);
        System.out.println(s2);

        // Utilizzo del factory method statico
        Spedizione s3 = GiornoSettimana.creaSpedizioneStatica(GiornoSettimana.SABATO, 12.00);
        System.out.println(s3);
    }
}
