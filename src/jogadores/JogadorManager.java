package jogadores;

import util.Entrada;
import util.Moeda;

import java.util.ArrayList;

/**
 * Classe responsável por gerenciar o CRUD de jogadores:
 * - Cadastrar
 * - Listar
 * - Remover
 * - Consultar ativos
 * - Definir saldo inicial
 */
public class JogadorManager {

    private final ArrayList<Jogador> jogadores = new ArrayList<>();
    private double saldoInicial = 1000;

    /**
      Exibe o menu de gerenciamento de jogadores.
     */
    public void menu() {
        int opcao;

        do {
            System.out.println("\n────────────────────────────────────");
            System.out.println("       GERENCIAMENTO DE JOGADORES   ");
            System.out.println("────────────────────────────────────");
            System.out.println("1. Cadastrar Jogador");
            System.out.println("2. Listar Jogadores");
            System.out.println("3. Remover Jogador");
            System.out.println("0. Voltar");
            System.out.println("────────────────────────────────────");

            opcao = Entrada.intUsuario("Escolha: ");

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> remover();
                case 0 -> System.out.println("Retornando...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    //==============================================================
    // MÉTODOS DE CRUD
    //==============================================================

    private void cadastrar() {
        if (jogadores.size() >= 6) {
            System.out.println("Limite máximo de 6 jogadores atingido.");
            return;
        }

        String nome = Entrada.stringUsuario("Nome do jogador: ");
        Jogador novo = new Jogador(nome, saldoInicial);
        jogadores.add(novo);

        System.out.println("Jogador cadastrado com saldo inicial de " + Moeda.formatar(saldoInicial));
    }

    private void listar() {
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        System.out.println("\nLISTA DE JOGADORES:");
        System.out.println("------------------------");

        for (Jogador j : jogadores) {
            System.out.println(j.getNome() + " | Saldo inicial: " + Moeda.formatar(saldoInicial));
        }
    }

    private void remover() {
        listar();
        String nome = Entrada.stringUsuario("\nNome do jogador para remover: ");

        boolean removido = jogadores.removeIf(j -> j.getNome().equalsIgnoreCase(nome));

        if (removido) {
            System.out.println("Jogador removido com sucesso.");
        } else {
            System.out.println("Jogador não encontrado.");
        }
    }

    //==============================================================
    // MÉTODOS AUXILIARES
    //==============================================================

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    /**
      Conta quantos jogadores ainda estão ativos (não falidos).
     */
    public int jogadoresAtivos() {
        int count = 0;

        for (Jogador j : jogadores) {
            if (j.ativo()) count++;
        }

        return count;
    }

    /**
      Exibe o vencedor com base no maior patrimônio.
     */
    public void exibirVencedor() {
        Jogador vencedor = null;
        double maiorPatrimonio = 0;

        for (Jogador j : jogadores) {
            double patrimonio = j.patrimonio();

            if (patrimonio > maiorPatrimonio) {
                maiorPatrimonio = patrimonio;
                vencedor = j;
            }
        }

        System.out.println("\n────────────────────────────────────");
        System.out.println("              FIM DE JOGO           ");
        System.out.println("────────────────────────────────────");
        System.out.println("Vencedor: " + vencedor.getNome());
        System.out.println("Patrimônio total: " + Moeda.formatar(maiorPatrimonio));
        System.out.println("────────────────────────────────────");
    }
}
