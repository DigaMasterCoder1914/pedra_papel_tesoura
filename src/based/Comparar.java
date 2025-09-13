package based;

public class Comparar {

	public void Compara() {

		if (mao.Escolha == escolha.papel && Mesa.EscolhA == escolha.pedra) {

			System.out.print("A mesa escolheu pedra\n");
			System.out.print("voce venceu a mesa");

		}

		if (mao.Escolha == escolha.tesoura && Mesa.EscolhA == escolha.pedra) {

			System.out.print("A mesa escolheu pedra\n");
			System.out.print("voce perdeu pra mesa");

		}

		if (mao.Escolha == escolha.pedra && Mesa.EscolhA == escolha.pedra) {

			System.out.print("A mesa escolheu pedra\n");
			System.out.print("voce empatou com a mesa");

		}
		if (mao.Escolha == escolha.papel && Mesa.EscolhA == escolha.tesoura) {

			System.out.print("A mesa escolheu tesoura\n");
			System.out.print("voce perdeu  pra mesa");

		}

		if (mao.Escolha == escolha.tesoura && Mesa.EscolhA == escolha.tesoura) {

			System.out.print("A mesa escolheu tesoura\n");
			System.out.print("voce empatou com a mesa");

		}

		if (mao.Escolha == escolha.pedra && Mesa.EscolhA == escolha.tesoura) {

			System.out.print("A mesa escolheu tesoura\n");
			System.out.print("voce venceu a mesa");

		}

		if (mao.Escolha == escolha.papel && Mesa.EscolhA == escolha.papel) {

			System.out.print("A mesa escolheu papel\n");
			System.out.print("voce empatou com a   mesa");

		}

		if (mao.Escolha == escolha.tesoura && Mesa.EscolhA == escolha.papel) {

			System.out.print("A mesa escolheu papel\n");
			System.out.print("voce venceu  a mesa");

		}

		if (mao.Escolha == escolha.pedra && Mesa.EscolhA == escolha.papel) {

			System.out.print("A mesa escolheu papel\n");
			System.out.print("voce perdeu pra mesa");

		}

	}

}
