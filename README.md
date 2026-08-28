# Calculadora SOAP

Web service SOAP em Java puro (JAX-WS / Jakarta XML Web Services) que publica
duas operacoes matematicas como endpoints independentes.

## Requisitos

- Java 21
- Maven 3.9+

## Como rodar

```bash
mvn exec:java
```

Ou com o jar executavel:

```bash
mvn package
java -jar target/Projeto-1.0-SNAPSHOT.jar
```

A porta padrao e `8080`; para trocar, passe como argumento:

```bash
java -jar target/Projeto-1.0-SNAPSHOT.jar 9090
```

Ao subir, a aplicacao imprime os WSDLs:

```
Calculadora SOAP no ar!
  WSDL divisao ......: http://localhost:8080/calcular/divisao?wsdl
  WSDL multiplicacao : http://localhost:8080/calcular/multiplicacao?wsdl
```

## Operacoes

Ambos os endpoints implementam a mesma interface `Operacao`:

| Metodo | Retorno |
| --- | --- |
| `mostrarNome()` | `DIVISAO` / `MULTIPLICACAO` |
| `mostrarOperador()` | `/` / `*` |
| `calcular(x, y)` | resultado da conta |
| `mostrarValor(x, y, r)` | `DIVISAO: 10 / 5 = 2` |

## Testando na mao

```bash
curl -X POST http://localhost:8080/calcular/divisao \
  -H 'Content-Type: text/xml;charset=UTF-8' \
  -d '<?xml version="1.0"?>
      <S:Envelope xmlns:S="http://schemas.xmlsoap.org/soap/envelope/">
        <S:Body>
          <ns2:calcular xmlns:ns2="http://service.senain116.com.br/">
            <arg0>10</arg0><arg1>4</arg1>
          </ns2:calcular>
        </S:Body>
      </S:Envelope>'
```

Resposta:

```xml
<return>2.5</return>
```

## Testes automatizados

```bash
mvn test
```

Os testes publicam os endpoints numa porta livre e os consomem via SOAP de
verdade (nao chamam as classes direto), cobrindo tambem a falha de divisao
por zero.

## Divisao por zero

`calcular(10, 0)` lanca `ArithmeticException`, que o JAX-WS converte em SOAP
Fault. Antes o servico devolvia `Infinity` silenciosamente.
