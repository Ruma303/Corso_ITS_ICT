package java2.comparators;

import java2.oop.models.Veicolo;

import java.util.Comparator;

public class VeicoliPerAnnoImmatricolazione implements Comparator<Veicolo> {
    @Override
    public int compare(Veicolo v1, Veicolo v2) {
        return Integer.compare(v1.getAnnoImmatricolazione(), v2.getAnnoImmatricolazione());
    }
}
