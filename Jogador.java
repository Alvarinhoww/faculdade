package faculdade;

public class Jogador {
	
	String nome;
	double pontuacao;
	int nivel;
	
	void subirDeNivel() {
		nivel++;
		System.out.println("O Jogador Subiu de Nível!");
		
	}

}
