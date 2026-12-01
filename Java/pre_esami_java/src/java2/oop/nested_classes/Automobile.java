package java2.oop.nested_classes;

public class Automobile {

    private String modello;

    public static class Motore {
        private int cilindrata;

        public Motore(int cilindrata) {
            this.cilindrata = cilindrata;
        }
    }
}

class TestStaticNested {
    public static void main(String[] args) {
        // L'istanza si crea direttamente senza bisogno di un oggetto ListaConcatenata
        Automobile.Motore a = new Automobile.Motore(1500);
    }
}