package br.com.marcelo.exception;

public class PedidoInvalidoException extends RegradeNegocioException {
    public PedidoInvalidoException(String message) {
        super(message);
    }
}
