package util;

import java.text.NumberFormat;
import java.util.Locale;

/**
 Classe utilitária responsável por formatar valores monetários
 seguindo o padrão brasileiro (R$ X.XXX,XX).
 */
public class Moeda {

    private static final NumberFormat formato =
            NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    /**
     Formata um valor numérico (double) para o padrão brasileiro de moeda.
     */
    public static String formatar(double valor) {
        return formato.format(valor);
    }
}
