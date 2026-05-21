package br.edu.logistica.servico;

import br.edu.logistica.modelo.StatusVeiculo;
import br.edu.logistica.modelo.Veiculo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class GerenciadorFrota implements FrotaService {
    private static GerenciadorFrota instancia;

    private final List<Veiculo> frota;
    private final Map<String, Veiculo> veiculosPorPlaca;

    private GerenciadorFrota() {
        this.frota = new ArrayList<>();
        this.veiculosPorPlaca = new HashMap<>();
    }

    public static synchronized GerenciadorFrota getInstancia() {
        if (instancia == null) {
            instancia = new GerenciadorFrota();
        }
        return instancia;
    }

    @Override
    public final void adicionarVeiculo(Veiculo veiculo) {
        Objects.requireNonNull(veiculo, "O veiculo e obrigatorio.");
        if (veiculosPorPlaca.containsKey(veiculo.getPlaca())) {
            throw new IllegalArgumentException("Ja existe um veiculo cadastrado com a placa " + veiculo.getPlaca() + ".");
        }

        frota.add(veiculo);
        veiculosPorPlaca.put(veiculo.getPlaca(), veiculo);
    }

    @Override
    public final void listarVeiculosDisponiveis() {
        System.out.println("Veiculos disponiveis:");
        for (Veiculo veiculo : frota) {
            if (veiculo.getStatus() == StatusVeiculo.DISPONIVEL) {
                System.out.println("- " + veiculo.getPlaca() + " | " + veiculo.getTipoCombustivel());
            }
        }
    }

    @Override
    public final void gerarRelatorioAutonomia() {
        System.out.println("Relatorio de autonomia:");
        for (Veiculo veiculo : frota) {
            System.out.printf("- %s | %.2f km%n", veiculo.getPlaca(), veiculo.calcularAutonomia());
        }
    }

    @Override
    public final Veiculo buscarPorPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            return null;
        }
        return veiculosPorPlaca.get(placa.trim().toUpperCase());
    }
}
