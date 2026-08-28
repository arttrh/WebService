package br.com.senain116;

import br.com.senain116.service.Divisao;
import br.com.senain116.service.Multiplicacao;
import br.com.senain116.service.Operacao;
import jakarta.xml.ws.Endpoint;
import jakarta.xml.ws.Service;
import jakarta.xml.ws.soap.SOAPFaultException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.xml.namespace.QName;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.URI;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Publica os endpoints de verdade em uma porta livre e consome via SOAP,
 * ou seja: testa o servico do jeito que um cliente real usaria.
 */
class CalculadoraSOAPTest {

    private static final String NS = "http://service.senain116.com.br/";

    private static Endpoint endpointDivisao;
    private static Endpoint endpointMultiplicacao;
    private static Operacao divisao;
    private static Operacao multiplicacao;

    @BeforeAll
    static void publicar() throws IOException {
        int porta = portaLivre();
        String base = "http://localhost:" + porta + "/calcular";

        endpointDivisao = Endpoint.publish(base + "/divisao", new Divisao());
        endpointMultiplicacao = Endpoint.publish(base + "/multiplicacao", new Multiplicacao());

        divisao = porta(base + "/divisao?wsdl", "DivisaoService");
        multiplicacao = porta(base + "/multiplicacao?wsdl", "MultiplicacaoService");
    }

    @AfterAll
    static void parar() {
        if (endpointDivisao != null) {
            endpointDivisao.stop();
        }
        if (endpointMultiplicacao != null) {
            endpointMultiplicacao.stop();
        }
    }

    private static Operacao porta(String wsdl, String nomeServico) throws IOException {
        URL url = URI.create(wsdl).toURL();
        Service service = Service.create(url, new QName(NS, nomeServico));
        return service.getPort(Operacao.class);
    }

    private static int portaLivre() throws IOException {
        try (ServerSocket socket = new ServerSocket(0)) {
            return socket.getLocalPort();
        }
    }

    @Test
    void divisaoCalculaPeloSOAP() {
        assertEquals(2.0, divisao.calcular(10, 5));
        assertEquals(2.5, divisao.calcular(5, 2));
        assertEquals("DIVISAO", divisao.mostrarNome());
        assertEquals("/", divisao.mostrarOperador());
    }

    @Test
    void multiplicacaoCalculaPeloSOAP() {
        assertEquals(50.0, multiplicacao.calcular(10, 5));
        assertEquals(-6.0, multiplicacao.calcular(-2, 3));
        assertEquals("MULTIPLICACAO", multiplicacao.mostrarNome());
        assertEquals("*", multiplicacao.mostrarOperador());
    }

    @Test
    void mostrarValorMontaAContaCompleta() {
        double r = divisao.calcular(10, 5);
        assertEquals("DIVISAO: 10 / 5 = 2", divisao.mostrarValor(10, 5, r));

        double m = multiplicacao.calcular(10, 5);
        assertEquals("MULTIPLICACAO: 10 * 5 = 50", multiplicacao.mostrarValor(10, 5, m));
    }

    @Test
    void mostrarValorPreservaDecimais() {
        assertEquals("DIVISAO: 5 / 2 = 2.5", divisao.mostrarValor(5, 2, 2.5));
    }

    @Test
    void divisaoPorZeroViraFaltSOAP() {
        SOAPFaultException erro = assertThrows(
                SOAPFaultException.class,
                () -> divisao.calcular(10, 0)
        );
        assertTrue(
                erro.getMessage().contains("Divisao por zero"),
                "mensagem inesperada: " + erro.getMessage()
        );
    }
}
