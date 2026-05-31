package classes;

import java.util.ArrayList;
import java.util.List;

public class Jogador implements Comparable<Jogador> {

    private String nome;
    List<Carta> mao = new ArrayList<Carta>();
    private boolean stand;

    public Jogador(String nome) {
        this.nome = nome;
    }

    public void hit(Carta carta) {
        mao.add(carta);
    }

    public int calculaPontos() {
        int total = 0;
        int quantidadeAs = 0;

        for (Carta carta : mao) {
            int valor = carta.getValor();
            if (valor == 11) {
                quantidadeAs++;
            }
            total += valor;
        }

        while (total > 21 && quantidadeAs > 0) {
            total -= 10;
            quantidadeAs--;
        }

        return total;
    }

    public void stand() {
        this.stand = true;
    }

    public boolean isStand() {
        return this.stand;
    }

    public String getNome() {
        return this.nome;
    }

    public ArrayList<Carta> getMao() {
        return (ArrayList<Carta>) this.mao;
    }

    public void impimeMao() {
        ArrayList<Baralho> baralhos;
    }

    @Override
    public int compareTo(Jogador o) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String toString() {
        return "\n" + nome + mao + "stand=" + stand + "\n";
    }

}