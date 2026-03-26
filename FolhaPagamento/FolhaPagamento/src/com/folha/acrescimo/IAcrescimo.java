package com.folha.acrescimo;

import com.folha.model.Contracheque;


public interface IAcrescimo {
  
    void aplicar(Contracheque contracheque);

  
    String getDescricao();
}
