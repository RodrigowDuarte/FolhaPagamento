package com.folha.model;


public class Funcionario {

    private String nome;
    private String cpf;
    private double salarioBruto;
    private int horasExtrasTrabalhadas;
    private boolean temValeTransporte;
    private double percentualValeTransporte; // ex: 6.0 = 6%

    public Funcionario(String nome, String cpf, double salarioBruto) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBruto = salarioBruto;
        this.horasExtrasTrabalhadas = 0;
        this.temValeTransporte = false;
        this.percentualValeTransporte = 6.0;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public double getSalarioBruto() { return salarioBruto; }
    public int getHorasExtrasTrabalhadas() { return horasExtrasTrabalhadas; }
    public boolean isTemValeTransporte() { return temValeTransporte; }
    public double getPercentualValeTransporte() { return percentualValeTransporte; }

    public void setHorasExtrasTrabalhadas(int horas) { this.horasExtrasTrabalhadas = horas; }
    public void setTemValeTransporte(boolean tem) { this.temValeTransporte = tem; }
    public void setPercentualValeTransporte(double percentual) { this.percentualValeTransporte = percentual; }
}
