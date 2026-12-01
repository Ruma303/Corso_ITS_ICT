package it.its.esercizi;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.SerializationFeature;
import it.its.corso.Prodotto;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonTest {

    private final static ObjectMapper mapper = mapper();

    static ObjectMapper mapper() {
        // Configurazione Jackson tramite ObjectMapper
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        return mapper;
    }

    static List<Prodotto> testJSON() {

        Prodotto p = new Prodotto("P01", "Mouse wireless", 29.50, 2);

        try {
            // Serializzazione
            String json = mapper.writeValueAsString(p);
            System.out.println("Serializzato: " + json);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        // Deserializzazione
        String arrivato = "{\"codice\":\"P02\",\"nome_prodotto\":\"Tastiera\",\"prezzo\":89.9,\"quantita\":1}";
        Prodotto letto = null;
        try {
            letto = mapper.readValue(arrivato, Prodotto.class);
            System.out.println("Deserializzato: " + letto + " totale riga " + letto.getTotaleRiga());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        // Serializzazione Lista
        List<Prodotto> lista = List.of(p, letto);
        try {
            String jsonLista = mapper.writeValueAsString(lista);
            // Superare il Type Erasure tramite TypeReference<> (classe anonima)
            List<Prodotto> riflette = mapper.readValue(jsonLista, new TypeReference<List<Prodotto>>() {
            });
            System.out.println("Riflette: " + riflette.size() + " -> " + riflette);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        //
        File f = new File("src/main/resources/prodotti.json");
        try {
            mapper.writeValue(f, lista);
            System.out.println("Scritto: " + f.getName() + " (" + f.length() + " bytes)");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return lista;
    }

    public static void main(String[] args) {
        System.out.println("Ciao da Maven\n");
        testJSON();
    }
}
