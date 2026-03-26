package com.folha.service;

import com.folha.acrescimo.IAcrescimo;
import com.folha.desconto.IDesconto;
import com.folha.model.Contracheque;
import com.folha.model.Funcionario;

import java.util.List;


public class FolhaPagamentoService {

    private final List<IDesconto> descontos;
    private final List<IAcrescimo> acrescimos;

   
    public FolhaPagamentoService(List<IDesconto> descontos, List<IAcrescimo> acrescimos) {
        this.descontos = descontos;
        this.acrescimos = acrescimos;
    }

  
    public Contracheque processar(Funcionario funcionario) {
        Contracheque contracheque = new Contracheque(funcionario);

        for (IAcrescimo acrescimo : acrescimos) {
            acrescimo.aplicar(contracheque);
        }

   
        for (IDesconto desconto : descontos) {
            desconto.aplicar(contracheque);
        }

        return contracheque;
    }
}
