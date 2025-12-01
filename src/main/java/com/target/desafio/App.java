package com.target.desafio;

import com.target.desafio.comissao.VendaProcessador;
import com.target.desafio.estoque.EstoqueGerenciador;
import com.target.desafio.estoque.MovimentacaoEstoque;
import com.target.desafio.estoque.Produto;
import com.target.desafio.estoque.TipoMovimentacao;
import com.target.desafio.juros.JurosCalculadora;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicação principal para demonstrar os 3 desafios
 */
public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║      DESAFIO TARGET - Aplicação de TDD com JUnit 5    ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();

        boolean continuar = true;

        while (continuar) {
            exibirMenuPrincipal();
            int opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    executarDesafio1();
                    break;
                case 2:
                    executarDesafio2();
                    break;
                case 3:
                    executarDesafio3();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("\n👋 Até logo!");
                    break;
                default:
                    System.out.println("\n❌ Opção inválida!");
            }

            if (continuar && opcao != 0) {
                System.out.println("\nPressione ENTER para continuar...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    MENU PRINCIPAL");
        System.out.println("=".repeat(60));
        System.out.println("1️⃣  - Desafio 1: Cálculo de Comissões");
        System.out.println("2️⃣  - Desafio 2: Controle de Estoque");
        System.out.println("3️⃣  - Desafio 3: Cálculo de Juros");
        System.out.println("0️⃣  - Sair");
        System.out.println("=".repeat(60));
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            int opcao = Integer.parseInt(scanner.nextLine());
            return opcao;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // ==================== DESAFIO 1 ====================
    private static void executarDesafio1() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("         DESAFIO 1: CÁLCULO DE COMISSÕES");
        System.out.println("=".repeat(60));
        System.out.println("Regras:");
        System.out.println("  • Vendas abaixo de R$100,00 → sem comissão");
        System.out.println("  • Vendas abaixo de R$500,00 → 1% de comissão");
        System.out.println("  • A partir de R$500,00 → 5% de comissão");
        System.out.println("=".repeat(60));

        try {
            VendaProcessador processador = new VendaProcessador();
            String relatorio = processador.gerarRelatorioComissoes();
            System.out.println("\n" + relatorio);
        } catch (IOException e) {
            System.err.println("❌ Erro ao processar vendas: " + e.getMessage());
        }
    }

    // ==================== DESAFIO 2 ====================
    private static void executarDesafio2() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("         DESAFIO 2: CONTROLE DE ESTOQUE");
        System.out.println("=".repeat(60));

        try {
            EstoqueGerenciador gerenciador = new EstoqueGerenciador();
            gerenciador.carregarEstoqueInicial();

            boolean continuar = true;

            while (continuar) {
                System.out.println("\n1 - Consultar Estoque");
                System.out.println("2 - Registrar Entrada");
                System.out.println("3 - Registrar Saída");
                System.out.println("4 - Ver Histórico de Movimentações");
                System.out.println("0 - Voltar");
                System.out.print("\nEscolha: ");

                int opcao = lerOpcao();

                switch (opcao) {
                    case 1:
                        consultarEstoque(gerenciador);
                        break;
                    case 2:
                        registrarMovimentacao(gerenciador, TipoMovimentacao.ENTRADA);
                        break;
                    case 3:
                        registrarMovimentacao(gerenciador, TipoMovimentacao.SAIDA);
                        break;
                    case 4:
                        exibirHistorico(gerenciador);
                        break;
                    case 0:
                        continuar = false;
                        break;
                    default:
                        System.out.println("❌ Opção inválida!");
                }
            }

        } catch (IOException e) {
            System.err.println("❌ Erro ao carregar estoque: " + e.getMessage());
        }
    }

    private static void consultarEstoque(EstoqueGerenciador gerenciador) {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("ESTOQUE ATUAL");
        System.out.println("-".repeat(60));

        List<Produto> produtos = gerenciador.listarProdutos();
        produtos.forEach(System.out::println);
    }

    private static void registrarMovimentacao(EstoqueGerenciador gerenciador, TipoMovimentacao tipo) {
        System.out.println("\n📦 Registrar " + tipo);
        System.out.println("-".repeat(60));

        consultarEstoque(gerenciador);

        System.out.print("\nCódigo do produto: ");
        int codigo = lerOpcao();

        Produto produto = gerenciador.obterProduto(codigo);
        if (produto == null) {
            System.out.println("❌ Produto não encontrado!");
            return;
        }

        System.out.print("Quantidade: ");
        int quantidade = lerOpcao();

        if (quantidade <= 0) {
            System.out.println("❌ Quantidade deve ser maior que zero!");
            return;
        }

        System.out.print("Descrição da movimentação: ");
        String descricao = scanner.nextLine();

        try {
            MovimentacaoEstoque mov = gerenciador.registrarMovimentacao(
                    codigo, tipo, quantidade, descricao);

            System.out.println("\n✅ Movimentação registrada com sucesso!");
            System.out.println("ID: " + mov.getId());
            System.out.println("Estoque final: " + gerenciador.consultarEstoque(codigo) + " un.");
        } catch (IllegalStateException e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }

    private static void exibirHistorico(EstoqueGerenciador gerenciador) {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("HISTÓRICO DE MOVIMENTAÇÕES");
        System.out.println("-".repeat(60));

        List<MovimentacaoEstoque> historico = gerenciador.obterHistoricoMovimentacoes();

        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
        } else {
            historico.forEach(System.out::println);
        }
    }

    // ==================== DESAFIO 3 ====================
    private static void executarDesafio3() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("         DESAFIO 3: CÁLCULO DE JUROS");
        System.out.println("=".repeat(60));
        System.out.println("Taxa de juros: 2,5% ao dia");
        System.out.println("=".repeat(60));

        JurosCalculadora calculadora = new JurosCalculadora();

        System.out.print("\nValor original: R$ ");
        try {
            double valor = Double.parseDouble(scanner.nextLine());

            if (valor < 0) {
                System.out.println("❌ Valor não pode ser negativo!");
                return;
            }

            System.out.print("Data de vencimento (dd/MM/yyyy): ");
            String dataVencStr = scanner.nextLine();
            LocalDate dataVencimento = LocalDate.parse(dataVencStr, formatter);

            LocalDate hoje = LocalDate.now();

            long diasAtraso = calculadora.calcularDiasAtraso(dataVencimento, hoje);
            double valorComJuros = calculadora.calcularValorComJuros(valor, dataVencimento, hoje);
            double juros = calculadora.calcularJuros(valor, dataVencimento, hoje);

            System.out.println("\n" + "-".repeat(60));
            System.out.println("RESULTADO DO CÁLCULO");
            System.out.println("-".repeat(60));
            System.out.printf("Valor original:      R$ %,.2f%n", valor);
            System.out.printf("Data de vencimento:  %s%n", dataVencimento.format(formatter));
            System.out.printf("Data de hoje:        %s%n", hoje.format(formatter));
            System.out.printf("Dias em atraso:      %d dias%n", diasAtraso);
            System.out.printf("Taxa aplicada:       %.1f%% (%.1f%% por dia)%n",
                    diasAtraso * 2.5, 2.5);
            System.out.printf("Valor dos juros:     R$ %,.2f%n", juros);
            System.out.printf("Valor total:         R$ %,.2f%n", valorComJuros);
            System.out.println("-".repeat(60));

            if (diasAtraso == 0) {
                System.out.println("✅ Pagamento em dia! Sem juros.");
            } else {
                System.out.println("⚠️  Pagamento em atraso!");
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Valor inválido!");
        } catch (DateTimeParseException e) {
            System.out.println("❌ Data inválida! Use o formato dd/MM/yyyy");
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }
}
