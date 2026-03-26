package com.folha.service;

import com.folha.model.Contracheque;

import java.util.Map;


public class ContrachequeImpressaoService {

    public void imprimir(Contracheque contracheque) {
        String linha = "=".repeat(50);
        System.out.println(linha);
        System.out.println("           CONTRACHEQUE");
        System.out.println(linha);
        System.out.printf("Funcionário : %s%n", contracheque.getFuncionario().getNome());
        System.out.printf("CPF         : %s%n", contracheque.getFuncionario().getCpf());
        System.out.printf("Salário Bruto: R$ %,.2f%n", contracheque.getFuncionario().getSalarioBruto());
        System.out.println(linha);

        if (!contracheque.getAcrescimos().isEmpty()) {
            System.out.println("ACRÉSCIMOS:");
            for (Map.Entry<String, Double> entrada : contracheque.getAcrescimos().entrySet()) {
                System.out.printf("  + %-30s R$ %,.2f%n", entrada.getKey(), entrada.getValue());
            }
        }

        if (!contracheque.getDescontos().isEmpty()) {
            System.out.println("DESCONTOS:");
            for (Map.Entry<String, Double> entrada : contracheque.getDescontos().entrySet()) {
                System.out.printf("  - %-30s R$ %,.2f%n", entrada.getKey(), entrada.getValue());
            }
        }

        System.out.println(linha);
        System.out.printf("SALÁRIO LÍQUIDO:              R$ %,.2f%n", contracheque.getSalarioLiquido());
        System.out.println(linha);
    }
}
