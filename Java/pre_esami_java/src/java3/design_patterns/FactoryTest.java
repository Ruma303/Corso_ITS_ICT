package java3.design_patterns;

import java3.design_patterns.notifiche.EmailNotifica;
import java3.design_patterns.notifiche.SmsNotifica;
import java3.design_patterns.notifiche.SocialNotifica;
import java3.models.*;

class PaymentStrategyFactory {
    static PaymentStrategy create(String tipo, String identificativo, Cliente extra, double saldoIniziale) {
        return switch (tipo) {
            case "credit" -> new CreditCardPayment(identificativo, extra, saldoIniziale);
            case "paypal" -> new PayPalPayment(identificativo, saldoIniziale);
            case "coin"   -> new DigitalCoin(identificativo, saldoIniziale);
            default -> throw new IllegalArgumentException("Strategia di pagamento non valida: " + tipo);
        };
    }
}

class NotificaFactory {
    public static Notifica create(String canale, String identificativo) {
        return switch (canale) {
            case "email"  -> new EmailNotifica(identificativo);
            case "sms"    -> new SmsNotifica(identificativo);
            case "social" -> new SocialNotifica(identificativo);
            default -> throw new IllegalArgumentException("Canale di notifica non valido: " + canale);
        };
    }
}

/*
class ProdottoFactory {
    static IProdotto create(TipoProdotto tipo, IProdotto base) {
        return switch (tipo) {
            case NUOVO -> new ProdottoNuovo(base);
            case USATO -> new ProdottoUsato(base);
            case RICONDIZIONATO -> new ProdottoRicondizionato(base);
        };
    }
}*/
