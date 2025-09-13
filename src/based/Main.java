package based;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		mao Mao = new mao(escolha.vazia);

		Mesa mesa = new Mesa(escolha.vazia);

		Comparar comparar = new Comparar();

		boolean continua = false;

		Scanner recebe = new Scanner(System.in);

		String resposta = " ";

		do {

			Mao.escolherEntre();
			Mao.escolhendo();
			mesa.GeraResposta();
			mesa.escolhendo();
			comparar.Compara();

			System.out.print("\nDeseja jogar novamente?\n");
			System.out.print("Em caso afirmativo digite sim");
			resposta = recebe.next();

			if (resposta.equalsIgnoreCase("sim")) {

				continua = true;

			} else {

				continua = false;

			}

		} while (continua == true);
	}

}
