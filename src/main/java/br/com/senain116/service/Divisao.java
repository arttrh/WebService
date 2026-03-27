package br.com.senain116.service;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.senain116.service.Operacao")
public class Divisao implements Operacao{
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
        return x / y;
    }

    @Override
    public String mostrarValor(double x, double y, double r) {
        return "Resultado do valor: " + mostrarNome() + "( " + x + y + ") E" + mostrarOperador();
    }
}
