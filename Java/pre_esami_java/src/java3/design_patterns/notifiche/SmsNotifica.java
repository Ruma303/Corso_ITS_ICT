package java3.design_patterns.notifiche;

import java3.design_patterns.Notifica;

public class SmsNotifica implements Notifica {
   private String numero;
    public SmsNotifica(String numero) { this.numero = numero; }

    @Override
    public void notifica(int scorta) {
        System.out.printf("[SMS a %s] scorta=%d%n", numero, scorta); // formato più compatto, tipico di un SMS
    }
}