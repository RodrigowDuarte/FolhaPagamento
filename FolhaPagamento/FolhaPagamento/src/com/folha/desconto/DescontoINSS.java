package com.folha.desconto;

import com.folha.model.Contracheque;


public class DescontoINSS implements IDesconto {

    @Override
    public void aplicar(Contracheque contracheque) {
        double salario = contracheque.getFuncionario().getSalarioBruto();
        double desconto = calcularINSS(salario);
        contracheque.adicionarDesconto(getDescricao(), desconto);
    }

    private double calcularINSS(double salario) {
        if (salario <= 1412.00) {
            return salario * 0.075;
        } else if (salario <= 2666.68) {
            return salario * 0.09;
        } else if (salario <= 4000.03) {
            return salario * 0.12;
        } else if (salario <= 7786.02) {
            return salario * 0.14;
        } else {
            return 908.86; 
        }
    }

    @Override
    public String getDescricao() {
        return "INSS";
    }
}
