package futebol.java;
import java.util.ArrayList;
import java.util.List;

public class Timedefutebol {
   
    private String Nome;
    private List<jogador> jogadores;
    private List<premiacao> premiacoes;

    public Timedefutebol(String nome) {
        this.Nome = nome;
        this.jogadores = new ArrayList<>();
        this.premiacoes = new ArrayList<>();
    }

    public void adicionarJogador(jogador jogador) {
        jogadores.add(jogador);
    }

    public void adicionarPremiacao(premiacao premiacao) {
        premiacoes.add(premiacao);
    }

    public void exibirInformacoes() {
        System.out.println("Time: " + Nome);
        System.out.println("Jogadores:");
        for (jogador j : jogadores) {
            System.out.println(" - " + j);
        }
        System.out.println("Premiações:");
        for (premiacao p : premiacoes) {
            System.out.println(" - " + p);
        }
    }
}
