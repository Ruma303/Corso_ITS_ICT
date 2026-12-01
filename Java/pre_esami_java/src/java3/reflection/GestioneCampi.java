package java3.reflection;

import java3.models.Cliente;

import java.lang.reflect.Field;

public class GestioneCampi {

    public static void verificaCampi(Cliente cliente) {

    }

    public static void manipolaCampi(Cliente cliente) {
        try {
            Class<?> classePersona = cliente.getClass();

            // Modifica di un campo privato tramite setAccessible
            Field campoNome = classePersona.getDeclaredField("nome");
            campoNome.setAccessible(true);

            System.out.println("Valore originale campo privato 'nome': " + campoNome.get(cliente));
            campoNome.set(cliente, "Alessandro");
            System.out.println("Nuovo valore campo privato 'nome': " + cliente.getNome());

            // Lettura e modifica di un campo statico privato
            Field campoStatico = classePersona.getDeclaredField("conteggioIstanze");
            campoStatico.setAccessible(true);
            System.out.println("Valore campo statico: " + campoStatico.get(null));
            campoStatico.set(null, 10);
            System.out.println("Nuovo valore campo statico: " + campoStatico.get(null));

        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Marco", "Sviluppatore");
        verificaCampi(cliente);
        // manipolaCampi(persona);
    }
}
