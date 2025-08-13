package faculdade;

public class Main {

	
	public static void main(String[] args) {
		
		Monstro monstro = new Monstro();
		monstro.nome = "Monster";
		monstro.vida = 999999;
		monstro.rugir();
		
		Jogador jogador1 = new Jogador();
		jogador1.nome = "Player1";
		jogador1.nivel = 3;
		jogador1.pontuacao = 777;
		
		Jogador jogador2 = new Jogador();
		jogador2.nome = "Player2";
		jogador2.nivel = 7;
		jogador2.pontuacao = 2352;
		
		jogador1.subirDeNivel();
		
		System.out.println(jogador1.nome + " Está no Nível: " + jogador1.nivel);
		System.out.println(jogador2.nome + " Está no Nível: " + jogador2.nivel);
		
		Inimigo inimigo = new Inimigo();
		inimigo.nome = "Arthur0212";
		inimigo.forca = 5000;
		inimigo.tipo = "Animal";
		inimigo.atacar();
		
		System.out.println(inimigo.nome + " Atacou o Jogador " + jogador1.nome);
		
		

	}
	
}
