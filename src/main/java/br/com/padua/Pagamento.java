package br.com.padua;

public interface Pagamento {
    String getNome();
    Double calcularValorFinal(Double valor);
    Boolean processar(Double valorFinal);
}
