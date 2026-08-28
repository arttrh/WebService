package br.com.senain116.service;

/** Formatacao compartilhada entre as operacoes. */
final class Operacoes {

    private Operacoes() {
    }

    static String formatar(String nome, String operador, double x, double y, double r) {
        return "%s: %s %s %s = %s".formatted(
                nome,
                numero(x),
                operador,
                numero(y),
                numero(r)
        );
    }

    /** Mostra 10 em vez de 10.0 quando o valor e inteiro. */
    private static String numero(double valor) {
        if (valor == Math.rint(valor) && !Double.isInfinite(valor)) {
            return String.valueOf((long) valor);
        }
        return String.valueOf(valor);
    }
}
