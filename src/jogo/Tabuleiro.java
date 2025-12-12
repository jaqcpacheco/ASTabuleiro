package jogo;

import casas.Casa;

/**
 * Representa o tabuleiro do jogo utilizando uma Lista Ligada Circular.
 *
 * Cada Casa aponta para a próxima, e a última aponta novamente para a primeira.
 * Isso permite um percurso contínuo e infinito, simulando perfeitamente
 * as voltas em um tabuleiro físico, além de facilitar a lógica
 * de pagamento de salário ao passar pela casa Início.
 */
public class Tabuleiro {

    private Casa inicio;
    private int tamanho = 0;

    /**
     Adiciona uma nova casa ao tabuleiro, mantendo a estrutura circular.
     */
    public void adicionarCasa(Casa nova) {

        // Primeira casa
        if (inicio == null) {
            inicio = nova;
            inicio.setProxima(inicio); // Circular
        } else {
            Casa atual = inicio;

            // Encontrar a última casa (a que aponta para início)
            while (atual.getProxima() != inicio) {
                atual = atual.getProxima();
            }

            // Inserir nova casa no fim da lista e fechar o ciclo
            atual.setProxima(nova);
            nova.setProxima(inicio);
        }

        tamanho++;
    }

    /**
     Retorna a casa inicial do tabuleiro.
     */
    public Casa getInicio() {
        return inicio;
    }

    /**
     Retorna quantas casas existem no tabuleiro.
     */
    public int getTamanho() {
        return tamanho;
    }
}
