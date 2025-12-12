package jogadores;

import casas.Casa;
import casas.CasaImovel;
import java.util.ArrayList;

/**
 * Representa um jogador participante da partida.
 * Cada jogador possui:
 * - um nome
 * - um saldo financeiro
 * - uma posição atual no tabuleiro (Casa)
 * - uma lista de propriedades adquiridas
 * - estado de atividade (ativo/falido)
 */
public class Jogador {

    private String nome;
    private double saldo;
    private Casa posicao;
    private ArrayList<CasaImovel> propriedades = new ArrayList<>();
    private boolean ativo = true;
    private double salarioBase;

    /**
     * Cria um novo jogador com saldo inicial pré-definido.
     */
    public Jogador(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
        this.salarioBase = saldoInicial;
    }

    //==============================================================
    // GETTERS E SETTERS
    //==============================================================

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Casa getPosicao() {
        return posicao;
    }

    public void setPosicao(Casa posicao) {
        this.posicao = posicao;
    }

    public double getSalario() {
        return salarioBase;
    }

    public void setSalarioBase(double salario) {
        this.salarioBase = salario;
    }

    public boolean ativo() {
        return ativo;
    }

    /**
     * Marca o jogador como falido.
     */
    public void falir() {
        this.ativo = false;
    }

    //==============================================================
    // MÉTODOS DE MOVIMENTAÇÃO
    //==============================================================

    /**
     * Move o jogador para a próxima casa da lista circular.
     */
    public void andar() {
        posicao = posicao.getProxima();
    }

    //==============================================================
    // MÉTODOS FINANCEIROS
    //==============================================================

    /**
     * Credita um valor no saldo do jogador.
     */
    public void creditar(double valor) {
        saldo += valor;
    }

    /**
     * Debita um valor do saldo do jogador.
     */
    public void debitar(double valor) {
        saldo -= valor;
    }

    //==============================================================
    // GERENCIAMENTO DE PROPRIEDADES
    //==============================================================

    /**
      Adiciona um imóvel à lista de propriedades adquiridas.
     */
    public void addPropriedade(CasaImovel imovel) {
        propriedades.add(imovel);
    }

    /**
      Calcula o patrimônio total:
      saldo + valor dos imóveis adquiridos.
     */
    public double patrimonio() {
        double total = saldo;

        for (CasaImovel im : propriedades) {
            total += im.getPreco();
        }

        return total;
    }
}
