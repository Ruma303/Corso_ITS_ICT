package java2.oop.nested_classes;

interface Operazione {
    void esegui();
}

public class AnonymousClass {
    static void main(String[] args) {
        // Non c'è bisogno di creare una classe a parte
        // La si istanzia al momento
        Operazione operazione = new Operazione() {
            @Override
            public void esegui() {
                System.out.println("Operazione eseguita!");
            }
        };
        operazione.esegui();

        Contenitore contenitore = new Contenitore();
        contenitore.esegui();
    }
}

class Contenitore {
    private String nome = "Contenitore";
    public void esegui() {
        Runnable runnable = new Runnable() {
            private String nome = "Anonima";
            @Override
            public void run() {
                // this fa riferimento alla classe interna
                System.out.println(this.nome);
                System.out.println(Contenitore.this.nome);
            }
        };
        runnable.run();
    }
}