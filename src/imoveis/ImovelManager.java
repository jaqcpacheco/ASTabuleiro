package imoveis;

import util.Entrada;
import util.Moeda;

import java.util.ArrayList;

/**
 * Classe responsável por gerenciar o CRUD de imóveis:
 * - Cadastrar novos imóveis
 * - Listar imóveis cadastrados
 * - Atualizar preço ou aluguel
 * - Remover imóveis
 * Também é responsável por fornecer a lista de imóveis para montagem do tabuleiro.
 */
public class ImovelManager {

    private final ArrayList<Imovel> imoveis = new ArrayList<>();

    /**
     Exibe o menu de gerenciamento de imóveis.
     */
    public void menu() {
        int opcao;

        do {
            System.out.println("\n=====================================");
            System.out.println("         GERENCIAMENTO DE IMÓVEIS    ");
            System.out.println("=====================================");
            System.out.println("1. Cadastrar Imóvel");
            System.out.println("2. Listar Imóveis");
            System.out.println("3. Atualizar Imóvel");
            System.out.println("4. Remover Imóvel");
            System.out.println("0. Voltar");
            System.out.println("=====================================");

            opcao = Entrada.intUsuario("Escolha: ");

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> remover();
                case 0 -> System.out.println("Retornando...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    //==============================================================
    // CRUD
    //==============================================================

    private void cadastrar() {
        if (imoveis.size() >= 40) {
            System.out.println("Limite máximo de 40 imóveis atingido.");
            return;
        }

        String nome = Entrada.stringUsuario("Nome do imóvel: ");
        double preco = Entrada.doubleUsuario("Preço do imóvel: ");
        double aluguel = Entrada.doubleUsuario("Valor do aluguel: ");

        imoveis.add(new Imovel(nome, preco, aluguel));

        System.out.println("Imóvel cadastrado com sucesso: " + nome);
    }

    /**
     Exibe todos os imóveis cadastrados.
     */
    private void listar() {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
            return;
        }

        System.out.println("\nLISTA DE IMÓVEIS:");
        System.out.println("-----------------------------------");

        for (Imovel im : imoveis) {
            System.out.println(im.getNome()
                    + " | Preço: " + Moeda.formatar(im.getPreco())
                    + " | Aluguel: " + Moeda.formatar(im.getAluguel()));
        }
    }

    /**
     Permite atualizar preço ou aluguel de um imóvel.
     */
    private void atualizar() {
        listar();

        String nome = Entrada.stringUsuario("\nNome do imóvel para atualizar: ");
        Imovel alvo = buscar(nome);

        if (alvo == null) {
            System.out.println("Imóvel não encontrado.");
            return;
        }

        System.out.println("1. Atualizar preço");
        System.out.println("2. Atualizar aluguel");

        int op = Entrada.intUsuario("Escolha: ");

        switch (op) {
            case 1 -> {
                double novoPreco = Entrada.doubleUsuario("Novo preço: ");
                alvo.setPreco(novoPreco);
                System.out.println("Preço atualizado para " + Moeda.formatar(novoPreco));
            }
            case 2 -> {
                double novoAluguel = Entrada.doubleUsuario("Novo aluguel: ");
                alvo.setAluguel(novoAluguel);
                System.out.println("Aluguel atualizado para " + Moeda.formatar(novoAluguel));
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    private void remover() {
        listar();

        String nome = Entrada.stringUsuario("\nNome do imóvel para remover: ");

        boolean removido = imoveis.removeIf(i -> i.getNome().equalsIgnoreCase(nome));

        if (removido) {
            System.out.println("Imóvel removido com sucesso.");
        } else {
            System.out.println("Imóvel não encontrado.");
        }
    }

    //==============================================================
    // MÉTODOS AUXILIARES
    //==============================================================

    /**
     Retorna a lista de imóveis cadastrados.
     */
    public ArrayList<Imovel> getImoveis() {
        return imoveis;
    }

    /**
      Busca um imóvel pelo nome.
     */
    private Imovel buscar(String nome) {
        for (Imovel i : imoveis) {
            if (i.getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return null;
    }
}
