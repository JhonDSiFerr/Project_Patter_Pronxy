package model;

public class OrcamentoReal implements Orcamento {

    private double valorBase;
    private double desconto;

    public OrcamentoReal(double valorBase, double desconto) {
        this.valorBase = valorBase;
        this.desconto = desconto;
    }

    @Override
    public double calcularValor() {
        return valorBase - desconto;
}
}