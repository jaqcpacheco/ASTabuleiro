package jogo;

import jogadores.*;
import imoveis.*;
import casas.*;
import util.*;

/**
 * Classe principal que gerencia toda a execução do jogo.
 * Responsabilidades:
 * - Exibir menus
 * - Configurar a partida
 * - Montar o tabuleiro (Lista Ligada Circular)
 * - Controlar rodadas, movimentação e interações
 * - Detectar falência e determinar o vencedor
 */
public class MotorDoJogo {

    private Tabuleiro tabuleiro = new Tabuleiro();
    private JogadorManager jogadorManager = new JogadorManager();
    private ImovelManager imovelManager = new ImovelManager();

    private double salario = 200;
    private int maxRodadas = 30;

    /**
      Exibe o menu principal do sistema.
     */
    public void menuPrincipal() {
        int op;

        do {
            System.out.println("\n=====================================");
            System.out.println("            MENU PRINCIPAL           ");
            System.out.println("=====================================");
            System.out.println("1. Gerenciar Imóveis");
            System.out.println("2. Gerenciar Jogadores");
            System.out.println("3. Configurações da Partida");
            System.out.println("4. Iniciar Jogo");
            System.out.println("0. Sair");
            System.out.println("=====================================");

            op = Entrada.intUsuario("Escolha uma opção: ");

            switch (op) {
                case 1 -> imovelManager.menu();
                case 2 -> jogadorManager.menu();
                case 3 -> configuracoes();
                case 4 -> iniciarJogo();
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida.");
            }

        } while (op != 0);
    }

    /**
     Permite configurar salário e limite de rodadas antes do jogo começar.
     */
    private void configuracoes() {
        System.out.println("\n========== CONFIGURAÇÕES ==========");
        salario = Entrada.doubleUsuario("Definir salário por volta: ");
        maxRodadas = Entrada.intUsuario("Definir número máximo de rodadas: ");
    }

    /**
      Constrói o tabuleiro com as casas cadastradas.
     */
    private void montarTabuleiro() {
        tabuleiro = new Tabuleiro();

        // Casa inicial
        tabuleiro.adicionarCasa(new CasaInicio("Início"));

        // Casas de imóveis
        for (var im : imovelManager.getImoveis()) {
            tabuleiro.adicionarCasa(new CasaImovel(im.getNome(), im.getPreco(), im.getAluguel()));
        }

        // Casas especiais
        tabuleiro.adicionarCasa(new CasaImposto("Imposto"));
        tabuleiro.adicionarCasa(new CasaRestituicao("Restituição"));
    }

    /**
      Inicia a partida e executa rodada por rodada.
     */
    private void iniciarJogo() {

        if (jogadorManager.getJogadores().size() < 2) {
            System.out.println("É necessário ao menos 2 jogadores para iniciar o jogo.");
            return;
        }

        if (imovelManager.getImoveis().size() < 10) {
            System.out.println("É necessário ao menos 10 imóveis cadastrados.");
            return;
        }

        montarTabuleiro();

        // Configuração inicial dos jogadores
        for (Jogador j : jogadorManager.getJogadores()) {
            j.setSaldo(jogadorManager.getSaldoInicial());
            j.setPosicao(tabuleiro.getInicio());
        }

        System.out.println("\n========== INÍCIO DO JOGO ==========");

        Dado dado = new Dado();
        int rodada = 1;

        while (rodada <= maxRodadas && jogadorManager.jogadoresAtivos() > 1) {

            System.out.println("\n-------------------------------------");
            System.out.println("              RODADA " + rodada);
            System.out.println("-------------------------------------");

            for (Jogador jogador : jogadorManager.getJogadores()) {

                if (!jogador.ativo())
                    continue;

                System.out.println("\nTurno de: " + jogador.getNome());

                int passos = dado.lancar() + dado.lancar();
                System.out.println("Movimentação: " + passos + " casas.");

                // Movimentação
                for (int i = 0; i < passos; i++) {
                    jogador.andar();

                    // Pagamento de salário ao passar pelo início
                    if (jogador.getPosicao() instanceof CasaInicio) {
                        jogador.creditar(salario);
                        System.out.println("Salário recebido: " + Moeda.formatar(salario));
                    }
                }

                // Casa final da movimentação
                System.out.println("Casa atual: " + jogador.getPosicao().getNome());
                jogador.getPosicao().acao(jogador);

                // Falência
                if (jogador.getSaldo() <= 0) {
                    jogador.falir();
                    System.out.println("Jogador " + jogador.getNome() + " foi declarado falido.");
                }
            }

            rodada++;
        }

        jogadorManager.exibirVencedor();
    }
}
