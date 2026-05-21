package br.edu.logistica.modelo;

import java.util.Objects;

public abstract class Veiculo {
    private final String placa;
    private final double capacidadeCarga;
    private StatusVeiculo status;
    private final TipoCombustivel tipoCombustivel;

    protected Veiculo(String placa, double capacidadeCarga, StatusVeiculo status, TipoCombustivel tipoCombustivel) {
        this.placa = validarPlaca(placa);
        this.capacidadeCarga = validarCapacidadeCarga(capacidadeCarga);
        this.status = Objects.requireNonNull(status, "O status do veiculo e obrigatorio.");
        this.tipoCombustivel = Objects.requireNonNull(tipoCombustivel, "O tipo de combustivel e obrigatorio.");
    }

    public abstract double calcularAutonomia();

    public final String getPlaca() {
        return placa;
    }

    public final double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public final StatusVeiculo getStatus() {
        return status;
    }

    public final void setStatus(StatusVeiculo status) {
        this.status = Objects.requireNonNull(status, "O status do veiculo e obrigatorio.");
    }

    public final TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    protected final double calcularAutonomiaBase() {
        return capacidadeCarga * tipoCombustivel.getFatorAutonomia();
    }

    private String validarPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("A placa do veiculo e obrigatoria.");
        }
        return placa.trim().toUpperCase();
    }

    private double validarCapacidadeCarga(double capacidadeCarga) {
        if (capacidadeCarga <= 0) {
            throw new IllegalArgumentException("A capacidade de carga deve ser maior que zero.");
        }
        return capacidadeCarga;
    }

    @Override
    public final String toString() {
        return "Veiculo{" +
                "placa='" + placa + '\'' +
                ", capacidadeCarga=" + capacidadeCarga +
                ", status=" + status +
                ", tipoCombustivel=" + tipoCombustivel +
                '}';
    }
}
