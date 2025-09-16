import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ProjetoJogoDaForca{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		ArrayList<String> palavrasSecretas = new ArrayList<>();//arraylist que tera 3 palavras

		palavrasSecretas.add("cobra");//indice 0, 5 letras
		palavrasSecretas.add("elefante");//indice 1, 8 letras
		palavrasSecretas.add("girafa");//indice 2,6 letras

		Random random = new Random();

		int tamanhoDoArrayList = palavrasSecretas.size();
		int indiceDaPalavraAleatoriaGerada = random.nextInt(tamanhoDoArrayList);
		String palavraSecreta = palavrasSecretas.get(indiceDaPalavraAleatoriaGerada);//seleciona uma palavra aleatoriamente

		ArrayList<Character> letrasDescobertas = new ArrayList<>();//para armazenar as letras descobertas

		for(int i = 0; i< palavraSecreta.length();i++){
			letrasDescobertas.add('_');//inicializa com traços para cada letra
		}

		int tentativas = 6;//numero maximo de tentativas
		boolean palavraFoiDescoberta = false;//adiciona uma flag para verificar se a palavra foi embora

		//enquanto a palavraFoiDescoberta nao for descoberta
		//ou ainda houver tentativas para descobrir o programa continuara
		while(!palavraFoiDescoberta && tentativas>0){
			System.out.println();
			System.out.println("Palavra: "+ letrasDescobertas);
			System.out.println("Chute uma letra");
			char chute = scanner.next().charAt(0);

			boolean acertou = false;
			for(int i=0; i<palavraSecreta.length();i++){//vou passar cada letra da palavra(5,6 ou 8)
				if(palavraSecreta.charAt(i)==chute){//verifica cada letra da palavra secreta se é igual ao chute
					letrasDescobertas.set(i,chute);//se for igual, eu coloco na lista de descobertas, na posição certa
					acertou = true;

				}
			}

			if(!acertou){
				tentativas--;
				System.out.println("Voce tem mais: "+tentativas+ " tentativas");
			}
			//Verifica se a palavra foi completamente descoberta
			//palavraFoiDescoberta recebe o resultado da operacao, true/false
			palavraFoiDescoberta = !letrasDescobertas.contains('_');		
		}
		if(palavraFoiDescoberta){
			System.out.println("Parabens, voce acertou! A palavra era: "+palavraSecreta);
		}else{
			System.out.println("Voce perdeu! A palavra era: "+ palavraSecreta);
		}

	}
}