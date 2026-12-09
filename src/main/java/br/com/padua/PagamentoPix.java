package br.com.padua;

public class PagamentoPix implements Pagamento {

    private String chave;

    public PagamentoPix(String chave) {
        this.chave = chave;
    }
    @Override
    public String getNome() {
        return "Pix";
    }

    @Override
    public Double calcularValorFinal(Double valor) {
        return valor * 0.95;
    }

    @Override
    public Boolean processar(Double valorFinal) {
        System.out.println("Pix de R$ " + ... + "aprovado");
        return true;
    }
}
