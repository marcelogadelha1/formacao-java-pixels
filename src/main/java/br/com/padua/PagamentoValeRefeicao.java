package br.com.padua;

public class PagamentoValeRefeicao implements Pagamento{
    @Override
    public String getNome() {
        return "Vale-Refeição";
    }

    @Override
    public Double calcularValorFinal(Double valor) {
        Double valorFinal = valor + 5.0;
        return valorFinal;
    }

    @Override
    public Boolean processar(Double valorFinal) {
        System.out.println("Compra no Vale-Refeição aprovada no valor de: " + String.format("%.2f", valorFinal) + ".");
        return true;
    }
}
