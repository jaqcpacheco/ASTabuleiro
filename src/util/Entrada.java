package util;

import java.util.Scanner;

/**
 Classe utilitária responsável por padronizar a entrada de dados pelo usuário.
 Aceita números com vírgula ou ponto e converte automaticamente.
 */
public class Entrada {

    private static final Scanner sc = new Scanner(System.in);

    /**
      Lê um valor inteiro informado pelo usuário.
     */
    public static int intUsuario(String mensagem) {
        System.out.print(mensagem);
        String entrada = sc.nextLine();
        return Integer.parseInt(entrada);
    }

    /**
      Lê um valor decimal informado pelo usuário.
     */
    public static double doubleUsuario(String mensagem) {
        System.out.print(mensagem);
        String entrada = sc.nextLine()
                .replace(".", "")
                .replace(",", ".");
        return Double.parseDouble(entrada);
    }

    /**
      Lê uma string informada pelo usuário.
     */
    public static String stringUsuario(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }
}
