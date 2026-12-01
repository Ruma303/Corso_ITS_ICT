package it.its.corso;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.util.List;

public class DemoJson {
    public static void main(String[] args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        Prodotto p = new Prodotto("P01", "Mouse wireless", 29.50, 2);

        System.out.println("=== OGGETTO -> JSON ===");
        String json = mapper.writeValueAsString(p);
        System.out.println(json);
        System.out.println("   nota: 'nome' e' diventato 'nome_prodotto' per @JsonProperty");
        System.out.println("   nota: totaleRiga NON c'e': e' @JsonIgnore");

        System.out.println("\n=== JSON -> OGGETTO ===");
        String arrivato = "{\"codice\":\"P02\",\"nome_prodotto\":\"Tastiera\",\"prezzo\":89.9,\"quantita\":1}";
        Prodotto letto = mapper.readValue(arrivato, Prodotto.class);
        System.out.println("   " + letto + "   totale riga " + letto.getTotaleRiga());

        System.out.println("\n=== UNA LISTA ===");
        List<Prodotto> lista = List.of(p, letto);
        String jsonLista = mapper.writeValueAsString(lista);
        System.out.println(jsonLista.replace("\n", "\n   "));

        List<Prodotto> rilette = mapper.readValue(jsonLista, new TypeReference<List<Prodotto>>() {});
        System.out.println("   rilette: " + rilette.size() + " -> " + rilette);

        System.out.println("\n=== DA E SU FILE ===");
        File f = new File("prodotti.json");
        mapper.writeValue(f, lista);
        System.out.println("   scritto " + f.getName() + " (" + f.length() + " byte)");
        List<Prodotto> daFile = mapper.readValue(f, new TypeReference<List<Prodotto>>() {});
        System.out.println("   riletto dal file: " + daFile);
        f.delete();

        System.out.println("\n=== UN CAMPO CHE NON ESISTE ===");
        try {
            mapper.readValue("{\"codice\":\"P03\",\"colore\":\"rosso\"}", Prodotto.class);
        } catch (Exception e) {
            System.out.println("   " + e.getClass().getSimpleName() + ": campo sconosciuto 'colore'");
            System.out.println("   si disattiva con mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)");
        }
    }
}
