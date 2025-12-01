package com.target.desafio.comissao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculadora de Comissão - Testes TDD")
class ComissaoCalculadoraTest {

    private final ComissaoCalculadora calculadora = new ComissaoCalculadora();

    @Test
    @DisplayName("Deve retornar 0 de comissão para vendas abaixo de R$100")
    void deveRetornarZeroParaVendasAbaixoDeCem() {
        // Arrange & Act & Assert
        assertEquals(0.0, calculadora.calcularComissao(99.99), 0.001);
        assertEquals(0.0, calculadora.calcularComissao(50.00), 0.001);
        assertEquals(0.0, calculadora.calcularComissao(0.01), 0.001);
    }

    @Test
    @DisplayName("Deve retornar 0 de comissão para venda de exatamente R$100")
    void deveRetornarZeroParaVendaDeCemReais() {
        // Arrange & Act & Assert
        assertEquals(0.0, calculadora.calcularComissao(100.00), 0.001);
    }

    @Test
    @DisplayName("Deve retornar 1% de comissão para vendas entre R$100 e R$500")
    void deveRetornarUmPorCentoParaVendasEntreCemEQuinhentos() {
        // Arrange & Act & Assert
        assertEquals(1.00, calculadora.calcularComissao(100.01), 0.001); // 1% de 100.01
        assertEquals(2.50, calculadora.calcularComissao(250.00), 0.001); // 1% de 250
        assertEquals(4.99, calculadora.calcularComissao(499.00), 0.001); // 1% de 499
    }

    @Test
    @DisplayName("Deve retornar 5% de comissão para vendas a partir de R$500")
    void deveRetornarCincoPorCentoParaVendasAcimaDe500() {
        // Arrange & Act & Assert
        assertEquals(25.00, calculadora.calcularComissao(500.00), 0.001); // 5% de 500
        assertEquals(50.00, calculadora.calcularComissao(1000.00), 0.001); // 5% de 1000
        assertEquals(75.00, calculadora.calcularComissao(1500.00), 0.001); // 5% de 1500
    }

    @ParameterizedTest(name = "Venda de R${0} deve gerar R${1} de comissão")
    @CsvSource({
            "0.00, 0.00", // Abaixo de 100
            "50.00, 0.00", // Abaixo de 100
            "99.99, 0.00", // Abaixo de 100
            "100.00, 0.00", // Exatamente 100 - sem comissão
            "100.01, 1.00", // Acima de 100 - 1%
            "250.00, 2.50", // Entre 100 e 500 - 1%
            "480.75, 4.81", // Entre 100 e 500 - 1%
            "499.99, 5.00", // Entre 100 e 500 - 1%
            "500.00, 25.00", // Exatamente 500 - 5%
            "950.75, 47.54", // Acima de 500 - 5%
            "1200.50, 60.03", // Acima de 500 - 5%
            "1800.00, 90.00" // Acima de 500 - 5%
    })
    void deveCalcularComissaoCorretamente(double valorVenda, double comissaoEsperada) {
        // Act
        double comissao = calculadora.calcularComissao(valorVenda);

        // Assert
        assertEquals(comissaoEsperada, comissao, 0.01);
    }

    @Test
    @DisplayName("Deve lançar exceção para valores negativos")
    void deveLancarExcecaoParaValoresNegativos() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularComissao(-10.00));
    }

    @Test
    @DisplayName("Deve retornar 0 para valor zero")
    void deveRetornarZeroParaValorZero() {
        // Arrange & Act & Assert
        assertEquals(0.0, calculadora.calcularComissao(0.00), 0.001);
    }
}
