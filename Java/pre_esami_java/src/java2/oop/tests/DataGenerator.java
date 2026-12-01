package java2.oop.tests;

import java2.oop.models.Auto;
import java2.oop.models.Cliente;
import java2.oop.models.Furgone;
import java2.oop.models.Veicolo;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DataGenerator {

    public static List<Veicolo> getVeicolo() {
        return List.of(
                new Auto("AB123CD", 2020, 1600),
                new Auto("EF456GH", 2018, 2000),
                new Auto("IJ789KL", 2022, 1200),
                new Auto("MN012OP", 2015, 1800),
                new Auto("QR345ST", 1400),

                new Furgone("UV678WX", 2019, 2500),
                new Furgone("YZ901AB", 2021, 3000),
                new Furgone("CD234EF", 2016, 1800),
                new Furgone("GH567IJ", 2023, 3500),
                new Furgone("KL890MN", 2000)
        );
    }

    public static List<Integer> getNumeri() {
        return IntStream.range(0, 100).boxed().collect(Collectors.toList());
    }

    public static List<String> getNomi() {
        return List.of(
                "Alessandro",
                "Matteo",
                "Lorenzo",
                "Gabriele",
                "Leonardo",
                "Francesco",
                "Andrea",
                "Riccardo",
                "Davide",
                "Tommaso"
        );
    }

    public static List<Cliente> getClienti() {
        return List.of(
                new Cliente("Mario", "Rossi", 20),
                new Cliente("Mario", "Bianchi"),
                new Cliente("Andrea", "Verdi", 35),
                new Cliente("Andrea", "Neri", 25),
                new Cliente("Luca", "Argenti", 48),
                new Cliente("Serena", "Gialli", 42)
        );
    }
}
