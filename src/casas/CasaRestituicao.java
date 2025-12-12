package casas;

import jogadores.Jogador;
import util.Moeda;

/**
  Casa de restituição: o jogador recebe 10% do valor do seu salário base.
 */
public class CasaRestituicao extends Casa {

    public CasaRestituicao(String nome) {
        super(nome);
    }

    @Override
    public void acao(Jogador jogador) {
        double valor = jogador.getSalario() * 0.10;

        jogador.creditar(valor);

        System.out.println("O jogador caiu na casa de Restituição.");
        System.out.println("Recebeu 10% do salário base: " + Moeda.formatar(valor));
    }
}
