package classes;

public class Carta {

    private int numero;
    private Naipe naipe;

    public Carta() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Naipe getNaipe() {
        return naipe;
    }

    public void setNaipe(Naipe Naipe) {
        this.naipe = Naipe;
    }

    public Carta(int numero, Naipe Naipe) {
        this.numero = numero;
        this.naipe = Naipe;
    }

    public int getValor() {
        if (numero == 1) {
            return 11;
        } else if (numero >= 2 && numero <= 10) {
            return numero;
        } else if (numero == 11 || numero == 12 || numero == 13) {
            return 10;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return numero + " de " + naipe;
    }
}