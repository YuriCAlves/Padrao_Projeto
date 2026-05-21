package br.edu.logistica.modelo;

public class Caminhao extends Veiculo implements Monitoravel {
    private final int eixos;

    public Caminhao(String placa, double capacidadeCarga, StatusVeiculo status, TipoCombustivel tipoCombustivel, int eixos) {
        super(placa, capacidadeCarga, status, tipoCombustivel);
        if (eixos <= 0) {
            throw new IllegalArgumentException("A quantidade de eixos deve ser maior que zero.");
        }
        this.eixos = eixos;
    }

    public final int getEixos() {
        return eixos;
    }

    @Override
    public double calcularAutonomia() {
        return calcularAutonomiaBase() / eixos;
    }

    @Override
    public void enviarCoordenadas() {
        System.out.println("Coordenadas enviadas via satelite para o caminhao " + getPlaca() + ".");
    }

    @Override
    public String obterLocalizacaoAtual() {
        return "Caminhao " + getPlaca() + " localizado no patio logistico central.";
    }
}
