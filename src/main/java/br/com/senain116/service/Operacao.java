package br.com.senain116.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.Style;

@WebService
@SOAPBinding(style = Style.DOCUMENT)
public interface Operacao {

    /** Nome da operacao, ex.: "DIVISAO". */
    @WebMethod
    String mostrarNome();

    /** Simbolo da operacao, ex.: "/". */
    @WebMethod
    String mostrarOperador();

    /** Executa a conta. */
    @WebMethod
    double calcular(double x, double y);

    /** Monta a conta por extenso, ex.: "DIVISAO: 10.0 / 5.0 = 2.0". */
    @WebMethod
    String mostrarValor(double x, double y, double r);
}
