package imoveis;

/**
 * Representa um imóvel disponível no tabuleiro para compra.
 *
 * Cada imóvel possui:
 * - um nome
 * - um preço de compra
 * - um valor de aluguel
 */
public class Imovel {

    private String nome;
    private double preco;
    private double aluguel;

    /**
     Cria um novo imóvel com preço e aluguel definidos.
     */
    public Imovel(String nome, double preco, double aluguel) {
        this.nome = nome;
        this.preco = preco;
        this.aluguel = aluguel;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getAluguel() {
        return aluguel;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setAluguel(double aluguel) {
        this.aluguel = aluguel;
    }
}
