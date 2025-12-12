package casas;

import jogadores.Jogador;

/**
 * Representa a casa inicial do tabuleiro.
 * Não executa ações além de informar ao jogador sua posição.
 * O pagamento de salário ocorre na movimentação ao passar por esta casa.
 */
public class CasaInicio extends Casa {

    public CasaInicio(String nome) {
        super(nome);
    }

    @Override
    public void acao(Jogador jogador) {
        System.out.println("O jogador está na casa de Início.");
    }
}
