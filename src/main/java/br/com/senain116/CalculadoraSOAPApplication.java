package br.com.senain116;

import br.com.senain116.service.Divisao;
import br.com.senain116.service.Multiplicacao;
import jakarta.xml.ws.Endpoint;

public class CalculadoraSOAPApplication {
    public static void main(String[] args) {
        System.out.println("Rodando a aplicacao");
        Endpoint.publish("http://localhost:8080/calcular/divisao", new Divisao()) ;
        Endpoint.publish("http://localhost:8080/calcular/multiplicacao", new Multiplicacao());
    }
}
