package java3.design_patterns;

import java3.models.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class CallbackTest {

    public static void main(String[] args) {

        List<Cliente> clienti = new ArrayList<>(
                List.of(
                        new Cliente("Mario", "Rossi"),
                        new Cliente("Ugo", "Bianchi"),
                        new Cliente("Piera", "Neri")
                )
        );

        debug(
                clienti,
                c -> System.out.println(c.getFullName()),
                () -> System.out.println("Finito.")
        );

        String[] paymentMethods = {"credit", "paypal", "coin"};

        List<PaymentStrategy> strategie = generatePaymentStrategies(
                paymentMethods,
                tipo -> switch (tipo) {
                    case "credit" -> PaymentStrategyFactory.create(tipo, "1234-5678-9012-3456", clienti.get(0), 2000.0);
                    case "paypal" -> PaymentStrategyFactory.create(tipo, "mario.rossi@example.com", null, 3500.0);
                    case "coin" -> PaymentStrategyFactory.create(tipo, "PizzaCoin", null, 5000.0);
                    default -> throw new IllegalArgumentException("Metodo sconosciuto: " + tipo);
                }
        );

        strategie.forEach(s -> System.out.println(s.getClass().getSimpleName() + " creata"));
    }

    public static void debug(List<Cliente> lista, Consumer<Cliente> element, Runnable task) {
        if (lista.isEmpty()) return;
        for (Cliente c : lista) element.accept(c);
        task.run();
    }

    public static List<PaymentStrategy> generatePaymentStrategies(
            String[] methods,
            Function<String, PaymentStrategy> generate
    ) {
        if (methods.length == 0) throw new IllegalArgumentException("Empty array");

        List<PaymentStrategy> strategie = new ArrayList<>();
        for (String m : methods) {
            strategie.add(generate.apply(m));
        }
        return strategie;
    }
}
