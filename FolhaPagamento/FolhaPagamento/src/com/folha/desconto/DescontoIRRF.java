package com.folha.desconto;

import com.folha.model.Contracheque;


public class DescontoIRRF implements IDesconto {

    @Override
    public void aplicar(Contracheque contracheque) {
        double salarioBruto = contracheque.getFuncionario().getSalarioBruto();

   
        double inss = contracheque.getDescontos().getOrDefault("INSS", 0.0);
        double baseCalculo = salarioBruto - inss;

        double desconto = calcularIRRF(baseCalculo);
        if (desconto > 0) {
            contracheque.adicionarDesconto(getDescricao(), desconto);
        }
    }

    private double calcularIRRF(double base) {
        if (base <= 2259.20) {
            return 0.0;
        } else if (base <= 2826.65) {
            return (base * 0.075) - 169.44;
        } else if (base <= 3751.05) {
            return (base * 0.15) - 381.44;
        } else if (base <= 4664.68) {
            return (base * 0.225) - 662.77;
        } else {
            return (base * 0.275) - 896.00;
        }
    }

    @Override
    public String getDescricao() {
        return "IRRF (Imposto de Renda)";
    }
}
