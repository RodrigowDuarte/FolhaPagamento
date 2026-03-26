package com.folha.acrescimo;

import com.folha.model.Contracheque;
import com.folha.model.Funcionario;


public class AcrescimoHorasExtras implements IAcrescimo {

    private static final int HORAS_MENSAIS = 220;
    private static final double ADICIONAL_HORA_EXTRA = 1.50;

    @Override
    public void aplicar(Contracheque contracheque) {
        Funcionario funcionario = contracheque.getFuncionario();
        int horasExtras = funcionario.getHorasExtrasTrabalhadas();

        if (horasExtras <= 0) {
            return;
        }

        double valorHoraNormal = funcionario.getSalarioBruto() / HORAS_MENSAIS;
        double valorHoraExtra = valorHoraNormal * ADICIONAL_HORA_EXTRA;
        double totalHorasExtras = valorHoraExtra * horasExtras;

        contracheque.adicionarAcrescimo(getDescricao(), totalHorasExtras);
    }

    @Override
    public String getDescricao() {
        return "Horas Extras (50%)";
    }
}
