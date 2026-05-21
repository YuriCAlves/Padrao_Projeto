package br.edu.logistica.servico;

import br.edu.logistica.modelo.Veiculo;

public interface FrotaService {
    void adicionarVeiculo(Veiculo veiculo);

    void listarVeiculosDisponiveis();

    void gerarRelatorioAutonomia();

    Veiculo buscarPorPlaca(String placa);
}
