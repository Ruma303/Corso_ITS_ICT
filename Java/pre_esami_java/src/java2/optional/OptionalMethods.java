package java2.optional;

import java.util.Optional;

public class OptionalMethods {

    static void main(String[] args) {
        Optional<Customer> c1 = findCustomer(null);
        c1.ifPresentOrElse(System.out::println, () -> System.out.println("Utente c1 non esistente"));
        Optional<Customer> c2 = findCustomer("test@example.com");
        c2.ifPresent(System.out::println);
    }

    static class Customer {
        private String name;

        public Customer(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            final StringBuffer sb = new StringBuffer("Customer{");
            sb.append("name='").append(name).append('\'');
            sb.append('}');
            return sb.toString();
        }
    }

    public static Optional<Customer> findCustomer(String email) {
        if (email == null || email.isEmpty()) {
            return Optional.empty();
        }
        if ("test@example.com".equals(email)) {
            return Optional.of(new Customer("Mario Rossi"));
        }
        return Optional.empty();
    }
}