package com.folha.model;

import java.util.LinkedHashMap;
import java.util.Map;


public class Contracheque {

    private final Funcionario funcionario;
    private final Map<String, Double> descontos = new LinkedHashMap<>();
    private final Map<String, Double> acrescimos = new LinkedHashMap<>();

    public Contracheque(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public void adicionarDesconto(String descricao, double valor) {
        descontos.put(descricao, valor);
    }

    public void adicionarAcrescimo(String descricao, double valor) {
        acrescimos.put(descricao, valor);
    }

    public double getTotalDescontos() {
        return descontos.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public double getTotalAcrescimos() {
        return acrescimos.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public double getSalarioLiquido() {
        return funcionario.getSalarioBruto() + getTotalAcrescimos() - getTotalDescontos();
    }

    public Funcionario getFuncionario() { return funcionario; }
    public Map<String, Double> getDescontos() { return descontos; }
    public Map<String, Double> getAcrescimos() { return acrescimos; }
}
