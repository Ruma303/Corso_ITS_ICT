package java2.oop.enums;

public enum Operazione {
    SOMMA {
        @Override
        public double esegui(double x, double y) {
            return x + y;
        }
    },
    SOTTRAZIONE {
        @Override
        public double esegui(double x, double y) {
            return x - y;
        }
    },
    MOLTIPLICAZIONE {
        @Override
        public double esegui(double x, double y) {
            return x * y;
        }
    },
    DIVISIONE {
        @Override
        public double esegui(double x, double y) {
            if (y == 0) {
                throw new ArithmeticException("Divisione per zero non consentita");
            }
            return x / y;
        }
    };

    // Tutte le costanti - classe dovranno implementare almeno questo metodo
    public abstract double esegui(double x, double y);

    public static void main(String[] args) {
        double a = 10;
        double b = 5;

        System.out.println("Somma: " + Operazione.valueOf("SOMMA").esegui(a, b));
        System.out.println("Sottrazione: " + Operazione.SOTTRAZIONE.esegui(a, b));
        System.out.println("Moltiplicazione: " + Operazione.MOLTIPLICAZIONE.esegui(a, b));
        System.out.println("Divisione: " + Operazione.DIVISIONE.esegui(a, b));

        for (Operazione op : Operazione.values()) {
            System.out.println(op + ": " + op.esegui(10, 2));
        }
    }
}