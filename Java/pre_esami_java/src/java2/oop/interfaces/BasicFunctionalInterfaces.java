package java2.oop.interfaces;

import java.util.function.*;

public class BasicFunctionalInterfaces {

    static void main(String[] args) {
        String test = "  teST  ";

        // Creazione UnaryOperator inline
        UnaryOperator<String> trimOperator = String::trim;

        // Applicazione diretta
        String risultatoTrim = trimOperator.apply(test);
        System.out.println("Risultato trim: '" + risultatoTrim + "'");

        // Utilizzo dei metodi clearString definiti nella classe
        clearString(test);

        // Dimostrazione della composizione tramite andThen e compose
        UnaryOperator<String> toLower = String::toLowerCase;
        UnaryOperator<String> addWrapper = s -> "[" + s + "]";

        // andThen: prima esegue toLower, poi applica addWrapper
        Function<String, String> operazioneCompostaAndThen = toLower.andThen(addWrapper);
        System.out.println("andThen: " + operazioneCompostaAndThen.apply(test));

        // compose: prima applica addWrapper, poi esegue toLower sull'intero risultato
        Function<String, String> operazioneCompostaCompose = toLower.compose(addWrapper);
        System.out.println("compose: " + operazioneCompostaCompose.apply(test));

        // Utilizzo dell'operatore identity
        UnaryOperator<String> identityOp = UnaryOperator.identity();
        System.out.println("Identity: '" + identityOp.apply(test) + "'");
    }

    static void clearString(String element) {
        // Method references applicati a UnaryOperator
        UnaryOperator<String> noWhiteSpaces = String::trim;
        UnaryOperator<String> lower = String::toLowerCase;

        // Applicazione sequenziale combinata
        String elaborato = lower.apply(noWhiteSpaces.apply(element));
        System.out.println("Stringa pulita e minuscola: '" + elaborato + "'");
    }
}
