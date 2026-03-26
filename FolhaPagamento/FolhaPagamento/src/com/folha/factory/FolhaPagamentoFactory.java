package com.folha.factory;

import com.folha.acrescimo.AcrescimoHorasExtras;
import com.folha.acrescimo.IAcrescimo;
import com.folha.desconto.DescontoINSS;
import com.folha.desconto.DescontoIRRF;
import com.folha.desconto.DescontoValeTransporte;
import com.folha.desconto.IDesconto;
import com.folha.service.FolhaPagamentoService;

import java.util.Arrays;
import java.util.List;

public class FolhaPagamentoFactory {

    public static FolhaPagamentoService criar() {
        List<IAcrescimo> acrescimos = Arrays.asList(
            new AcrescimoHorasExtras()
         
        );

        List<IDesconto> descontos = Arrays.asList(
            new DescontoINSS(),
            new DescontoIRRF(),      
            new DescontoValeTransporte()
      
        );

        return new FolhaPagamentoService(descontos, acrescimos);
    }
}
