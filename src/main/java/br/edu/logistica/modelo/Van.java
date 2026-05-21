package br.edu.logistica.modelo;

public class Van extends Veiculo {
    private final boolean possuiRefrigeracao;

    public Van(String placa, double capacidadeCarga, StatusVeiculo status, TipoCombustivel tipoCombustivel, boolean possuiRefrigeracao) {
        super(placa, capacidadeCarga, status, tipoCombustivel);
        this.possuiRefrigeracao = possuiRefrigeracao;
    }

    public final boolean isPossuiRefrigeracao() {
        return possuiRefrigeracao;
    }

    @Override
    public double calcularAutonomia() {
        double autonomia = calcularAutonomiaBase();
        return possuiRefrigeracao ? autonomia * 0.85 : autonomia;
    }
}
