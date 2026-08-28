package br.com.senain116.service;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.senain116.service.Operacao")
public class Divisao implements Operacao {

    @Override
    public String mostrarNome() {
        return "DIVISAO";
    }

    @Override
    public String mostrarOperador() {
        return "/";
    }

    @Override
    public double calcular(double x, double y) {
        if (y == 0) {
            // Sem isso o servico devolveria Infinity/NaN em vez de avisar o erro.
            throw new ArithmeticException("Divisao por zero nao e permitida!");
        }
        return x / y;
    }

    @Override
    public String mostrarValor(double x, double y, double r) {
        return Operacoes.formatar(mostrarNome(), mostrarOperador(), x, y, r);
    }
}
