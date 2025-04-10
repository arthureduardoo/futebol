package futebol.java;


	public class Main {
	    public static void main(String[] args) {
	        Timedefutebol time = new Timedefutebol("Futebol Clube Exemplo");

	        jogador j1 = new jogador("Carlos", 25, "Atacante");
	        jogador j2 = new jogador("Lucas", 30, "Goleiro");

	        premiacao p1 = new premiacao("Campeonato Estadual", 2022);
	        premiacao p2 = new premiacao("Copa Nacional", 2023);

	        time.adicionarJogador(j1);
	        time.adicionarJogador(j2);

	        time.adicionarPremiacao(p1);
	        time.adicionarPremiacao(p2);

	        time.exibirInformacoes();
	    }
	}



