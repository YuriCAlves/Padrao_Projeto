package br.edu.logistica.modelo;

public enum TipoCombustivel {
    DIESEL(5.5),
    GASOLINA(10.2),
    ELETRICO(15.0);

    private final double fatorAutonomia;

    TipoCombustivel(double fatorAutonomia) {
        this.fatorAutonomia = fatorAutonomia;
    }

    public double getFatorAutonomia() {
        return fatorAutonomia;
    }
}
