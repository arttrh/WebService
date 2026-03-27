package br.com.senain116.service;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.senain116.service.Operacao")
public class Multiplicacao implements Operacao{


    @Override
    public String mostrarNome() {
        return "MULTIPLICACAO";
    }

    @Override
    public String mostrarOperador() {
        return "*";
    }
    git commit -m "Criando um WebService"

    @Override
    public double calcular(double x, double y) {
        return x * y;
    }

    @Override
    public String mostrarValor(double x, double y, double r) {
        return "Resultado da conta: " + mostrarNome() + "Operacao: " + "( " + x + y + " ) E" + mostrarOperador() ;
    }
}
