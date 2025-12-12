package casas;

import jogadores.Jogador;
import util.Moeda;

/**
  Representa um imóvel que pode ser comprado por um jogador.
  Caso o imóvel já tenha um dono, o jogador que parar aqui paga aluguel.
 */
public class CasaImovel extends Casa {

    private double preco;
    private double aluguel;
    private Jogador dono;

    public CasaImovel(String nome, double preco, double aluguel) {
        super(nome);
        this.preco = preco;
        this.aluguel = aluguel;
    }

    public double getPreco() {
        return preco;
    }

    public double getAluguel() {
        return aluguel;
    }

    public Jogador getDono() {
        return dono;
    }

    @Override
    public void acao(Jogador jogador) {

        // Imóvel ainda sem dono → opção de compra
        if (dono == null) {
            System.out.println("Imóvel disponível para compra.");
            System.out.println("Preço: " + Moeda.formatar(preco));

            if (jogador.getSaldo() >= preco) {
                jogador.debitar(preco);
                jogador.addPropriedade(this);
                dono = jogador;

                System.out.println("Imóvel adquirido com sucesso por " + Moeda.formatar(preco) + ".");
            } else {
                System.out.println("Saldo insuficiente para comprar este imóvel.");
            }
            return;
        }

        // Imóvel já tem dono → pagar aluguel
        if (dono != jogador) {
            System.out.println("Este imóvel pertence a " + dono.getNome() + ".");
            System.out.println("Aluguel devido: " + Moeda.formatar(aluguel));

            jogador.debitar(aluguel);
            dono.creditar(aluguel);

            System.out.println(jogador.getNome() + " pagou aluguel a " +
                    dono.getNome() + " no valor de " + Moeda.formatar(aluguel));
        }
    }
}
