package based;

import java.util.Scanner;

public class mao {

	public static escolha Escolha;

	Scanner recebe = new Scanner(System.in);

	public int escolheu_oque;

	public mao(escolha Escolha) {

		mao.Escolha = Escolha;
	}

	public void escolherEntre() {

		System.out.print("Escolha 0 para papel,1 para pedra e 2 para tesoura");
		escolheu_oque = recebe.nextInt();

	}

	public void escolhendo() {

		switch (escolheu_oque) {
		case 0:
			papel();
			break;
		case 1:
			pedra();
			break;
		case 2:
			tesoura();
			break;
		default:
			System.out.print("Saida invalida,fim do programa!");
			System.exit(1);
		}

	}

	public void pedra() {

		mao.Escolha = escolha.pedra;

	}

	public void papel() {

		mao.Escolha = escolha.papel;

	}

	public void tesoura() {

		mao.Escolha = escolha.tesoura;

	}

}
