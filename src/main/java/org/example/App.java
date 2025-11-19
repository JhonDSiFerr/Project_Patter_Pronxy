package org.example;

import model.Orcamento;
import model.orcamentoProxy;
import model.OrcamentoReal;

public class App  {
    public static void main(String[] args) {


        OrcamentoReal orcamentoReal = new OrcamentoReal(1000.0, 150.0);


        Orcamento proxy = new orcamentoProxy(orcamentoReal);

        double resultado = proxy.calcularValor();

        System.out.println("Valor final do orçamento: R$ " + resultado);
    }
}