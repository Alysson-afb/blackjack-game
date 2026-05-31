package classes;

import java.util.Collections;
import java.util.LinkedList;

public class Baralho {

    LinkedList<Carta> cartas = new LinkedList<>();

    public Baralho() {
        for (Naipe n : Naipe.values()) {
            for (int i = 1; i < 13; i++) {
                Carta c = new Carta(i, n);
                cartas.add(c);
            }
        }
    }

    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    public Carta pegarProximaCarta() {
        return cartas.remove();
    }

    public LinkedList<Carta> getCartas() {
        return cartas;
    }
}