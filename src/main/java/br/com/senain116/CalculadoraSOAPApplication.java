package br.com.senain116;

import br.com.senain116.service.Divisao;
import br.com.senain116.service.Multiplicacao;
import jakarta.xml.ws.Endpoint;

import java.util.List;

public class CalculadoraSOAPApplication {

    private static final int PORTA_PADRAO = 8080;

    public static void main(String[] args) throws InterruptedException {
        int porta = resolverPorta(args);
        String base = "http://localhost:" + porta + "/calcular";

        List<Endpoint> endpoints = List.of(
                Endpoint.publish(base + "/divisao", new Divisao()),
                Endpoint.publish(base + "/multiplicacao", new Multiplicacao())
        );

        System.out.println("Calculadora SOAP no ar!");
        System.out.println("  WSDL divisao ......: " + base + "/divisao?wsdl");
        System.out.println("  WSDL multiplicacao : " + base + "/multiplicacao?wsdl");
        System.out.println("Ctrl+C para parar.");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            endpoints.forEach(Endpoint::stop);
            System.out.println("\nServicos encerrados.");
        }));

        // Segura o processo enquanto os endpoints estao publicados.
        Thread.currentThread().join();
    }

    private static int resolverPorta(String[] args) {
        if (args.length == 0) {
            return PORTA_PADRAO;
        }
        try {
            return Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Porta invalida '" + args[0] + "', usando " + PORTA_PADRAO + ".");
            return PORTA_PADRAO;
        }
    }
}
