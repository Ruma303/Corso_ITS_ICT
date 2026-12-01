package java3.design_patterns;

import java3.models.Cliente;

// * Strategy
@FunctionalInterface
interface PaymentStrategy {
    double pay(double amount);
}

// * Concrete Strategies
class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private Cliente cardHolderName;
    private double saldo;

    public CreditCardPayment(String cardNumber, Cliente cardHolderName, double saldoIniziale) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.saldo = saldoIniziale;
    }

    @Override
    public double pay(double amount) {
        if (amount > saldo) {
            throw new IllegalArgumentException("Credito insufficiente sulla carta " + cardNumber + " intestata a " + cardHolderName.getFullName());
        }
        saldo -= amount;
        System.out.println("Pagamento di " + amount + " euro con carta " + cardNumber + ". Saldo residuo: " + saldo);
        return saldo;
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;
    private double saldo;

    public PayPalPayment(String email, double saldo) {
        this.email = email;
        this.saldo = saldo;
    }

    @Override
    public double pay(double amount) {
        if (amount > saldo) {
            throw new IllegalArgumentException("Credito insufficiente sull'account PayPal " + email);
        }

        saldo -= amount;
        System.out.println("Pagamento di " + amount + " euro effettuato tramite account PayPal " + email + ". Saldo residuo: " + saldo);
        return saldo;
    }
}

class DigitalCoin implements PaymentStrategy {
    private String coinName;
    private double saldo;

    public DigitalCoin(String coinName, double saldo) {
        this.coinName = coinName;
        this.saldo = saldo;
    }

    @Override
    public double pay(double amount) {
        if (amount > saldo) {
            throw new IllegalArgumentException("Credito insufficiente sulla moneta digitale " + coinName);
        }
        saldo -= amount;
        System.out.println("Pagamento di " + amount + " euro effettuato tramite account moneta digitale " + coinName +  ". Saldo residuo: " + saldo);
        return saldo;
    }
}

// * Context
class ShoppingCart {
    private PaymentStrategy paymentStrategy; // Composizione: Riferimento all'oggetto Strategy

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public double withdraw(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Strategia di pagamento non impostata.");
        }
        try {
            return paymentStrategy.pay(amount);
        } catch (IllegalArgumentException e) {
            System.out.println("Pagamento fallito con " + paymentStrategy.getClass().getSimpleName() + ": " + e.getMessage());
            throw e; // rilancio: il chiamante sa che il pagamento non è andato a buon fine
        }
    }
}

public class StrategyTest {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Selezione della strategia con carta di credito
        cart.setPaymentStrategy(
                new CreditCardPayment(
                        "1234-5678-9012-3456",
                        new Cliente("Mario", "Rossi"),
                        2000.00
                ));
        cart.withdraw(150.0);

        // Modifica dinamica della strategia a runtime verso PayPal
        cart.setPaymentStrategy(new PayPalPayment("mario.rossi@example.com", 3500.00));
        cart.withdraw(75.5);

        // Modifica dinamica della strategia a runtime verso DigitalCoin
        cart.setPaymentStrategy(new DigitalCoin("PizzaCoin", 5000.00));
        cart.withdraw(40000);
    }
}
