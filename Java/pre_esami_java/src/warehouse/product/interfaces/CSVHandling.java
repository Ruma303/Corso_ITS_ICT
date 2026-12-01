package warehouse.product.interfaces;

public interface CSVHandling<E> {

    // Converte oggetto in riga CSV
    String objToLine();
}
