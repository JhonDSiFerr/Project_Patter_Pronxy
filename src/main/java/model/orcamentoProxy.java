package model;


public class orcamentoProxy implements Orcamento {

    private OrcamentoReal orcamentoReal;

    public orcamentoProxy(OrcamentoReal orcamentoReal) {
        this.orcamentoReal = orcamentoReal;
    }

    @Override
    public double calcularValor() {
        try {
            System.out.println("Processando orçamento... Aguarde 6 segundos.");
            Thread.sleep(6000); // atraso de 6 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return orcamentoReal.calcularValor();
}
}
