package java3.reflection;

public class GetClassExample {

    public static void main(String[] args) {
        try {
            // Metodo 1: Tramite istanza con getClass()
            String istanzaTesto = "Esempio Reflection";
            Class<?> classeDaIstanza = istanzaTesto.getClass();

            // Metodo 2: Tramite Class Literal (.class)
            Class<String> classeDaLiteral = String.class;
            Class<Integer> tipoPrimitivo = int.class;

            // Metodo 3: Tramite nome qualificato con Class.forName()
            Class<?> classeDinamica = Class.forName("java.lang.String");

            System.out.println("Classe da istanza: " + classeDaIstanza.getName());
            System.out.println("Classe da literal: " + classeDaLiteral.getName());
            System.out.println("Classe dinamica: " + classeDinamica.getName());
            System.out.println("Tipo primitivo: " + tipoPrimitivo.getName());

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}