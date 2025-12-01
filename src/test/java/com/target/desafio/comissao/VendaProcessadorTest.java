package com.target.desafio.comissao;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Processador de Vendas - Testes TDD")
class VendaProcessadorTest {

    private VendaProcessador processador;

    @BeforeEach
    void setUp() {
        processador = new VendaProcessador();
    }

    @Test
    @DisplayName("Deve carregar vendas do arquivo JSON")
    void deveCarregarVendasDoJSON() throws IOException {

        List<Venda> vendas = processador.carregarVendas();


        assertNotNull(vendas);
        assertFalse(vendas.isEmpty());
        assertTrue(vendas.size() > 0);
    }

    @Test
    @DisplayName("Deve processar vendas e agrupar por vendedor")
    void deveAgruparVendasPorVendedor() throws IOException {

        Map<String, List<Venda>> vendasPorVendedor = processador.agruparVendasPorVendedor();


        assertNotNull(vendasPorVendedor);
        assertTrue(vendasPorVendedor.containsKey("João Silva"));
        assertTrue(vendasPorVendedor.containsKey("Maria Souza"));
        assertTrue(vendasPorVendedor.containsKey("Carlos Oliveira"));
        assertTrue(vendasPorVendedor.containsKey("Ana Lima"));
    }

    @Test
    @DisplayName("Deve calcular comissões totais por vendedor")
    void deveCalcularComissoesTotaisPorVendedor() throws IOException {

        Map<String, Double> comissoes = processador.calcularComissoesPorVendedor();


        assertNotNull(comissoes);
        assertTrue(comissoes.containsKey("João Silva"));
        assertTrue(comissoes.containsKey("Maria Souza"));
        assertTrue(comissoes.containsKey("Carlos Oliveira"));
        assertTrue(comissoes.containsKey("Ana Lima"));

        // Verificar que todos os valores são positivos
        comissoes.values().forEach(valor -> assertTrue(valor >= 0));
    }

    @Test
    @DisplayName("Deve calcular comissão correta para João Silva")
    void deveCalcularComissaoCorretaParaJoaoSilva() throws IOException {

        // Vendas de João Silva:
        // 1200.50 -> 60.025 (5%)
        // 950.75 -> 47.5375 (5%)
        // 1800.00 -> 90.00 (5%)
        // 1400.30 -> 70.015 (5%)
        // 1100.90 -> 55.045 (5%)
        // 1550.00 -> 77.50 (5%)
        // 1700.80 -> 85.04 (5%)
        // 250.30 -> 2.503 (1%)
        // 480.75 -> 4.8075 (1%)
        // 320.40 -> 3.204 (1%)
        // Total esperado: ~495.68


        Map<String, Double> comissoes = processador.calcularComissoesPorVendedor();


        double comissaoJoao = comissoes.get("João Silva");
        assertEquals(495.68, comissaoJoao, 0.5); // Margem de erro devido a arredondamentos
    }

    @Test
    @DisplayName("Deve gerar relatório formatado de comissões")
    void deveGerarRelatorioFormatado() throws IOException {

        String relatorio = processador.gerarRelatorioComissoes();


        assertNotNull(relatorio);
        assertTrue(relatorio.contains("João Silva"));
        assertTrue(relatorio.contains("Maria Souza"));
        assertTrue(relatorio.contains("Carlos Oliveira"));
        assertTrue(relatorio.contains("Ana Lima"));
        assertTrue(relatorio.contains("R$"));
    }

    @Test
    @DisplayName("Deve validar estrutura dos dados carregados")
    void deveValidarEstruturaDosVendas() throws IOException {

        List<Venda> vendas = processador.carregarVendas();


        vendas.forEach(venda -> {
            assertNotNull(venda.getVendedor());
            assertFalse(venda.getVendedor().isEmpty());
            assertTrue(venda.getValor() >= 0);
        });
    }
}
