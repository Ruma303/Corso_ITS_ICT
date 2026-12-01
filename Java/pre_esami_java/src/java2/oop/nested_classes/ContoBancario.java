package java2.oop.nested_classes;

public class ContoBancario {
    private String intestatario;
    private double saldo;

    public ContoBancario(String intestatario, double saldo) {
        this.intestatario = intestatario;
        this.saldo = saldo;
    }

    public class Operazione {
        private double importo;

        public Operazione(double importo) {
            this.importo = importo;
        }

        public void esegui() {
            saldo -= importo;
            System.out.println("Operazione effettuata da " + intestatario);
            System.out.println("Nuovo saldo: " + saldo);
        }
    }
}

class Main {
    public static void main(String[] args) {
        ContoBancario conto1 = new ContoBancario("Mario", 1000);
        ContoBancario conto2 = new ContoBancario("Luca", 2000);

        // Le inner class necessitano dell'istanza della classe esterna
        ContoBancario.Operazione op1 = conto1.new Operazione(100);
        ContoBancario.Operazione op2 = conto2.new Operazione(300);

        op1.esegui();
        op2.esegui();
    }
}