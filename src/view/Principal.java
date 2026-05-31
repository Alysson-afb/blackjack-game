package view;

import classes.Baralho;
import classes.Carta;
import classes.Jogador;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Baralho baralho = new Baralho();
        baralho.embaralhar();

        ArrayList<Jogador> jogadores = new ArrayList<>();

        System.out.println("----------------- Qtd Jogadores ------------------");
        System.out.println("Quantos Jogadores Irao Participar?");
        int qtdJogadores = teclado.nextInt();
        teclado.nextLine(); //limpando Buffer
        System.out.println("------------------ Nome Jogadores ------------------");

        for (int i = 0; i < qtdJogadores; i++) {
            System.out.println("Qual o Nome do Jogador? ");
            String nomeJogador = teclado.nextLine();
            Jogador jogador = new Jogador(nomeJogador);
            jogadores.add(jogador);
            jogador.hit(baralho.pegarProximaCarta());
            jogador.hit(baralho.pegarProximaCarta());

        }

        Jogador Dealer = new Jogador("Dealer");

        System.out.println("----------------- Iniciando Jogo -----------------");
        for (Jogador jogadorAtual : jogadores) {

            boolean jogando = true;

            while (jogando && jogadorAtual.calculaPontos() <= 21) {
                System.out.println("Jogador: " + jogadorAtual.getNome()
                        + "\n" + jogadorAtual.getMao()
                        + " = Mao Vale " + jogadorAtual.calculaPontos() + " Pontos ");

                System.out.println("[H] Hit  ou  [S] Stand");
                String opcao = teclado.nextLine().toUpperCase();
                switch (opcao) {
                    case "H":
                        jogadorAtual.hit(baralho.pegarProximaCarta());
                        System.out.println("Pontos Atual: " + jogadorAtual.calculaPontos());
                        System.out.println("-------------------------------------------------");
                        break;
                    case "S":
                        jogadorAtual.stand();
                        System.out.println("Pontos Atual: " + jogadorAtual.calculaPontos());
                        System.out.println("-------------------------------------------------");
                        jogando = false;
                        break;
                    default:
                        System.out.println("Opcao invalida. Escolha [H] Hit  ou  [S] Stand");
                        System.out.println("-------------------------------------------------");
                }
            }
        }

        System.out.println("--------------- Jogadas do Dealer: ---------------");
        jogadores.add(Dealer);
        while (Dealer.calculaPontos() < 16) {
            Dealer.hit(baralho.pegarProximaCarta());
            System.out.println("Dealer: " + Dealer.getMao() + " = " + Dealer.calculaPontos() + " Pontos ");
        }

        System.out.println("------------------- Resultado --------------------");
        int pontosDealer = Dealer.calculaPontos();

        for (int i = 0; i < jogadores.size() - 1; i++) {
            int pontosJogador = jogadores.get(i).calculaPontos();
            System.out.print("Jogador: " + jogadores.get(i).getNome() + " = ");

            if (pontosJogador > 21) {
                System.out.println("Estourou e Perdeu");
            } else if (pontosDealer > 21 || pontosJogador > pontosDealer) {
                System.out.println("Ganhou");
            } else if (pontosJogador == pontosDealer) {
                System.out.println("Empate");
            } else {
                System.out.println("Perdeu");
            }
            System.out.println("-------------------------------------------------");
        }

        if (Dealer.calculaPontos() > 21) {
            System.out.println("Dealer terminou com " + Dealer.calculaPontos() + " pontos. Estourou e Perdeu");
        } else {
            System.out.println("Dealer terminou com " + Dealer.calculaPontos() + " pontos");
        }
        System.out.println("-------------------------------------------------");
    }
}
