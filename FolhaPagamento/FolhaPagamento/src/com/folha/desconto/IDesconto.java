package com.folha.desconto;

import com.folha.model.Contracheque;


public interface IDesconto {
  
    void aplicar(Contracheque contracheque);

    String getDescricao();
}
