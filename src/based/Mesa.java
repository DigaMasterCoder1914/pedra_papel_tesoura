package based;

import java.security.SecureRandom;

public class Mesa {

	SecureRandom gerar = new SecureRandom();

	private int Resposta;

	public static escolha EscolhA;

	public Mesa(escolha EscolhA) {

		Mesa.EscolhA = EscolhA;
	}

	public void GeraResposta() {

		Resposta = gerar.nextInt(3);
	}

	public void escolhendo() {

		switch (Resposta) {
		case 0:
			papel();
			break;
		case 1:
			pedra();
			break;
		case 2:
			tesoura();
			break;

		}

	}

	public void pedra() {

		Mesa.EscolhA = escolha.pedra;

	}

	public void papel() {

		Mesa.EscolhA = escolha.papel;

	}

	public void tesoura() {

		Mesa.EscolhA = escolha.tesoura;

	}

}
