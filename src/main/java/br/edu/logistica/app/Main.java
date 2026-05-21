package br.edu.logistica.app;

import br.edu.logistica.modelo.Caminhao;
import br.edu.logistica.modelo.Monitoravel;
import br.edu.logistica.modelo.StatusVeiculo;
import br.edu.logistica.modelo.TipoCombustivel;
import br.edu.logistica.modelo.Van;
import br.edu.logistica.modelo.Veiculo;
import br.edu.logistica.servico.FrotaService;
import br.edu.logistica.servico.GerenciadorFrota;

import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final FrotaService GERENCIADOR = GerenciadorFrota.getInstancia();

    public static void main(String[] args) {
        cadastrarDadosIniciais();

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");
            executarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("Sistema finalizado.");
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("=== LogiTrack - Gerenciamento de Frota ===");
        System.out.println("1 - Cadastrar caminhao");
        System.out.println("2 - Cadastrar van");
        System.out.println("3 - Listar veiculos disponiveis");
        System.out.println("4 - Gerar relatorio de autonomia");
        System.out.println("5 - Buscar veiculo por placa");
        System.out.println("6 - Enviar coordenadas de caminhao");
        System.out.println("0 - Sair");
    }

    private static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarCaminhao();
            case 2 -> cadastrarVan();
            case 3 -> GERENCIADOR.listarVeiculosDisponiveis();
            case 4 -> GERENCIADOR.gerarRelatorioAutonomia();
            case 5 -> buscarPorPlaca();
            case 6 -> enviarCoordenadas();
            case 0 -> {
            }
            default -> System.out.println("Opcao invalida.");
        }
    }

    private static void cadastrarDadosIniciais() {
        try {
            GERENCIADOR.adicionarVeiculo(new Caminhao("ABC1D23", 1200.0, StatusVeiculo.DISPONIVEL, TipoCombustivel.DIESEL, 4));
            GERENCIADOR.adicionarVeiculo(new Van("XYZ9A87", 600.0, StatusVeiculo.EM_VIAGEM, TipoCombustivel.GASOLINA, true));
            GERENCIADOR.adicionarVeiculo(new Van("ELE0T10", 450.0, StatusVeiculo.DISPONIVEL, TipoCombustivel.ELETRICO, false));
        } catch (IllegalArgumentException erro) {
            System.out.println("Dados iniciais ja cadastrados.");
        }
    }

    private static void cadastrarCaminhao() {
        System.out.println();
        System.out.println("Cadastro de caminhao");
        String placa = lerTexto("Placa: ");
        double capacidadeCarga = lerDouble("Capacidade de carga: ");
        StatusVeiculo status = lerStatus();
        TipoCombustivel tipoCombustivel = lerTipoCombustivel();
        int eixos = lerInteiro("Quantidade de eixos: ");

        try {
            GERENCIADOR.adicionarVeiculo(new Caminhao(placa, capacidadeCarga, status, tipoCombustivel, eixos));
            System.out.println("Caminhao cadastrado com sucesso.");
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro ao cadastrar caminhao: " + erro.getMessage());
        }
    }

    private static void cadastrarVan() {
        System.out.println();
        System.out.println("Cadastro de van");
        String placa = lerTexto("Placa: ");
        double capacidadeCarga = lerDouble("Capacidade de carga: ");
        StatusVeiculo status = lerStatus();
        TipoCombustivel tipoCombustivel = lerTipoCombustivel();
        boolean possuiRefrigeracao = lerBooleano("Possui refrigeracao? (S/N): ");

        try {
            GERENCIADOR.adicionarVeiculo(new Van(placa, capacidadeCarga, status, tipoCombustivel, possuiRefrigeracao));
            System.out.println("Van cadastrada com sucesso.");
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro ao cadastrar van: " + erro.getMessage());
        }
    }

    private static void buscarPorPlaca() {
        String placa = lerTexto("Informe a placa: ");
        Veiculo veiculo = GERENCIADOR.buscarPorPlaca(placa);

        if (veiculo == null) {
            System.out.println("Veiculo nao encontrado.");
            return;
        }

        System.out.println("Veiculo encontrado:");
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Status: " + veiculo.getStatus());
        System.out.println("Combustivel: " + veiculo.getTipoCombustivel());
        System.out.printf("Autonomia: %.2f km%n", veiculo.calcularAutonomia());
    }

    private static void enviarCoordenadas() {
        String placa = lerTexto("Informe a placa do caminhao: ");
        Veiculo veiculo = GERENCIADOR.buscarPorPlaca(placa);

        if (veiculo == null) {
            System.out.println("Veiculo nao encontrado.");
            return;
        }

        if (veiculo instanceof Monitoravel monitoravel) {
            monitoravel.enviarCoordenadas();
            System.out.println(monitoravel.obterLocalizacaoAtual());
            return;
        }

        System.out.println("Este veiculo nao possui monitoramento por satelite.");
    }

    private static StatusVeiculo lerStatus() {
        System.out.println("Status:");
        StatusVeiculo[] statusDisponiveis = StatusVeiculo.values();
        for (int i = 0; i < statusDisponiveis.length; i++) {
            System.out.println((i + 1) + " - " + statusDisponiveis[i]);
        }

        int opcao = lerOpcaoValida("Escolha o status: ", statusDisponiveis.length);
        return statusDisponiveis[opcao - 1];
    }

    private static TipoCombustivel lerTipoCombustivel() {
        System.out.println("Tipo de combustivel:");
        TipoCombustivel[] tiposDisponiveis = TipoCombustivel.values();
        for (int i = 0; i < tiposDisponiveis.length; i++) {
            System.out.println((i + 1) + " - " + tiposDisponiveis[i]);
        }

        int opcao = lerOpcaoValida("Escolha o combustivel: ", tiposDisponiveis.length);
        return tiposDisponiveis[opcao - 1];
    }

    private static int lerOpcaoValida(String mensagem, int limite) {
        int opcao;
        do {
            opcao = lerInteiro(mensagem);
            if (opcao < 1 || opcao > limite) {
                System.out.println("Opcao invalida.");
            }
        } while (opcao < 1 || opcao > limite);
        return opcao;
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return SCANNER.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(SCANNER.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero decimal valido.");
            }
        }
    }

    private static boolean lerBooleano(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem).trim();
            if (resposta.equalsIgnoreCase("S")) {
                return true;
            }
            if (resposta.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Digite S para sim ou N para nao.");
        }
    }
}
