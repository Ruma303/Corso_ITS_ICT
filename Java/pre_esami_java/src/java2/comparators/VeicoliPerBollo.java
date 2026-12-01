package java2.comparators;

import java2.oop.models.Veicolo;
import java.util.Comparator;

public class VeicoliPerBollo implements Comparator<Veicolo> {
    @Override
    public int compare(Veicolo v1, Veicolo v2) {
        return Double.compare(v1.costoBollo(), v2.costoBollo());
    }
}
