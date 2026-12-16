package br.com.marcelo.exception;

public class EstoqueInsuficienteException extends RuntimeException {

    private final String nomeProduto;
    private final Integer solicitado, disponivel;

    public EstoqueInsuficienteException(String nomeProduto, Integer solicitado, Integer disponivel) {

        super("Estoque insuficiente de " + nomeProduto + ": solicitado "
                + solicitado + ", disponivel " + " disponivel " + disponivel + ".");
        this.nomeProduto = nomeProduto;
        this.solicitado = solicitado;
        this.disponivel = disponivel;
    }

    public Integer getSolicitado() {
        return solicitado;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public Integer getDisponivel() {
        return disponivel;
    }
}
