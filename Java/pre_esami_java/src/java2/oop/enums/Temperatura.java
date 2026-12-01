package java2.oop.enums;

interface Convertibile {
    double converti(double celsius);
}

public enum Temperatura implements Convertibile {
    FAHRENHEIT {
        @Override
        public double converti(double celsius) {
            return celsius * 9 / 5 + 32;
        }
    },
    KELVIN {
        @Override
        public double converti(double celsius) {
            return celsius + 273.15;
        }
    };
}

class InterfacesTest {
    public static void main(String[] args) {
        double celsius = 25;

        for (Temperatura t : Temperatura.values()) {
            System.out.println(t + ": " + t.converti(celsius));
        }
    }
}