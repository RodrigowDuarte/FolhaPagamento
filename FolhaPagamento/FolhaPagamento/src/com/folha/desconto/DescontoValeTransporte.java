package com.folha.desconto;

import com.folha.model.Contracheque;
import com.folha.model.Funcionario;


public class DescontoValeTransporte implements IDesconto {

    @Override
    public void aplicar(Contracheque contracheque) {
        Funcionario funcionario = contracheque.getFuncionario();

        if (!funcionario.isTemValeTransporte()) {
            return;
        }

        double salario = funcionario.getSalarioBruto();
        double percentual = funcionario.getPercentualValeTransporte() / 100.0;
        double desconto = salario * percentual;

        contracheque.adicionarDesconto(getDescricao(), desconto);
    }

    @Override
    public String getDescricao() {
        return "Vale Transporte";
    }
}
