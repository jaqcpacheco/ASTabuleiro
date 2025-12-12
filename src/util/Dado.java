package util;

import java.util.Random;

/**
  Representa um dado comum de 6 faces utilizado para movimentação no jogo.
 */
public class Dado {

    private final Random random = new Random();

    /**
      Lança o dado e retorna um valor entre 1 e 6.
     */
    public int lancar() {
        return random.nextInt(6) + 1;
    }
}
