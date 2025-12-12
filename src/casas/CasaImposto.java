package casas;

import jogadores.Jogador;
import util.Moeda;

/**
  Casa de imposto: o jogador paga 5% do seu patrimônio total.
 */
public class CasaImposto extends Casa {

    public CasaImposto(String nome) {
        super(nome);
    }

    @Override
    public void acao(Jogador jogador) {
        double imposto = jogador.patrimonio() * 0.05;

        jogador.debitar(imposto);

        System.out.println("O jogador caiu na casa de Imposto.");
        System.out.println("Imposto calculado (5% do patrimônio): " + Moeda.formatar(imposto));
    }
}
