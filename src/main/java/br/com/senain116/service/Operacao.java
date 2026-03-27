package br.com.senain116.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.Style;


@WebService
@SOAPBinding(style = Style.DOCUMENT)
public interface Operacao {

    @WebMethod
    String mostrarNome();

    @WebMethod
    String mostrarOperador();

    @WebMethod
    double calcular(double x, double y);

    @WebMethod
    String mostrarValor(double x, double y, double r);

}
