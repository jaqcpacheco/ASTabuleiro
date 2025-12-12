package casas;

import jogadores.Jogador;

public abstract class Casa {

    private String nome;
    private Casa proxima;

    /**
      Cria uma casa com o nome especificado.
     */
    public Casa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    /**
      Retorna a próxima casa na lista circular.
     */
    public Casa getProxima() {
        return proxima;
    }

    /**
      Define a próxima casa na lista circular.
     */
    public void setProxima(Casa proxima) {
        this.proxima = proxima;
    }

    /**
      Executa a ação correspondente quando um jogador para nesta casa.
      Cada implementação (imóvel, imposto, início, etc.) define sua lógica.
     */
    public abstract void acao(Jogador jogador);
}
