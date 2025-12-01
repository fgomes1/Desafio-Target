package com.target.desafio.juros;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculadora de Juros - Testes TDD")
class JurosCalculadoraTest {

    private final JurosCalculadora calculadora = new JurosCalculadora();

    @Nested
    @DisplayName("Testes de Cálculo de Dias em Atraso")
    class CalculoDiasAtraso {

        @Test
        @DisplayName("Deve retornar 0 dias para data de vencimento futura")
        void deveRetornarZeroDiasParaVencimentoFuturo() {

            LocalDate vencimento = LocalDate.now().plusDays(10);
            LocalDate hoje = LocalDate.now();


            long dias = calculadora.calcularDiasAtraso(vencimento, hoje);


            assertEquals(0, dias);
        }

        @Test
        @DisplayName("Deve retornar 0 dias para vencimento hoje")
        void deveRetornarZeroDiasParaVencimentoHoje() {

            LocalDate vencimento = LocalDate.now();
            LocalDate hoje = LocalDate.now();


            long dias = calculadora.calcularDiasAtraso(vencimento, hoje);


            assertEquals(0, dias);
        }

        @Test
        @DisplayName("Deve calcular dias em atraso corretamente")
        void deveCalcularDiasAtrasoCorretamente() {

            LocalDate vencimento = LocalDate.of(2025, 11, 1);
            LocalDate hoje = LocalDate.of(2025, 11, 11);


            long dias = calculadora.calcularDiasAtraso(vencimento, hoje);


            assertEquals(10, dias);
        }

        @ParameterizedTest(name = "{2} dias de atraso entre {0} e {1}")
        @CsvSource({
                "2025-11-01, 2025-11-02, 1",
                "2025-11-01, 2025-11-06, 5",
                "2025-11-01, 2025-11-11, 10",
                "2025-10-15, 2025-11-14, 30",
                "2025-01-01, 2025-02-01, 31"
        })
        void deveCalcularDiasAtrasoParametrizado(String vencStr, String hojeStr, long diasEsperados) {

            LocalDate vencimento = LocalDate.parse(vencStr);
            LocalDate hoje = LocalDate.parse(hojeStr);


            long dias = calculadora.calcularDiasAtraso(vencimento, hoje);


            assertEquals(diasEsperados, dias);
        }
    }

    @Nested
    @DisplayName("Testes de Cálculo de Juros")
    class CalculoJuros {

        @Test
        @DisplayName("Deve aplicar 2,5% ao dia de juros")
        void deveAplicarDoisEMeioPorCentoAoDia() {

            double valor = 1000.00;
            LocalDate vencimento = LocalDate.of(2025, 11, 1);
            LocalDate hoje = LocalDate.of(2025, 11, 2); // 1 dia de atraso


            double valorComJuros = calculadora.calcularValorComJuros(valor, vencimento, hoje);


            // 1 dia * 2,5% = 2,5% de multa
            assertEquals(1025.00, valorComJuros, 0.01);
        }

        @Test
        @DisplayName("Deve calcular juros para 10 dias de atraso")
        void deveCalcularJurosParaDezDias() {

            double valor = 1000.00;
            LocalDate vencimento = LocalDate.of(2025, 11, 1);
            LocalDate hoje = LocalDate.of(2025, 11, 11); // 10 dias de atraso


            double valorComJuros = calculadora.calcularValorComJuros(valor, vencimento, hoje);


            // 10 dias * 2,5% = 25% de multa
            assertEquals(1250.00, valorComJuros, 0.01);
        }

        @Test
        @DisplayName("Deve retornar valor original para vencimento futuro")
        void deveRetornarValorOriginalParaVencimentoFuturo() {

            double valor = 500.00;
            LocalDate vencimento = LocalDate.now().plusDays(5);
            LocalDate hoje = LocalDate.now();


            double valorComJuros = calculadora.calcularValorComJuros(valor, vencimento, hoje);


            assertEquals(500.00, valorComJuros, 0.01);
        }

        @Test
        @DisplayName("Deve retornar valor original para vencimento hoje")
        void deveRetornarValorOriginalParaVencimentoHoje() {

            double valor = 750.00;
            LocalDate vencimento = LocalDate.now();
            LocalDate hoje = LocalDate.now();


            double valorComJuros = calculadora.calcularValorComJuros(valor, vencimento, hoje);


            assertEquals(750.00, valorComJuros, 0.01);
        }

        @ParameterizedTest(name = "R${0} com {1} dias = R${2}")
        @CsvSource({
                "100.00, 0, 100.00", // Sem atraso
                "100.00, 1, 102.50", // 1 dia - 2,5%
                "100.00, 2, 105.00", // 2 dias - 5%
                "100.00, 4, 110.00", // 4 dias - 10%
                "200.00, 5, 225.00", // 5 dias - 12,5%
                "500.00, 10, 625.00", // 10 dias - 25%
                "1000.00, 20, 1500.00", // 20 dias - 50%
                "1000.00, 40, 2000.00" // 40 dias - 100%
        })
        void deveCalcularJurosCorretamente(double valor, int diasAtraso, double valorEsperado) {

            LocalDate vencimento = LocalDate.now().minusDays(diasAtraso);
            LocalDate hoje = LocalDate.now();


            double valorComJuros = calculadora.calcularValorComJuros(valor, vencimento, hoje);


            assertEquals(valorEsperado, valorComJuros, 0.01);
        }
    }

    @Nested
    @DisplayName("Testes de Validação")
    class Validacoes {

        @Test
        @DisplayName("Deve lançar exceção para valor negativo")
        void deveLancarExcecaoParaValorNegativo() {

            LocalDate vencimento = LocalDate.now();
            LocalDate hoje = LocalDate.now();


            assertThrows(IllegalArgumentException.class,
                    () -> calculadora.calcularValorComJuros(-100.00, vencimento, hoje));
        }

        @Test
        @DisplayName("Deve permitir valor zero")
        void devePermitirValorZero() {

            LocalDate vencimento = LocalDate.now().minusDays(5);
            LocalDate hoje = LocalDate.now();


            double resultado = calculadora.calcularValorComJuros(0.00, vencimento, hoje);


            assertEquals(0.00, resultado, 0.01);
        }

        @Test
        @DisplayName("Deve lançar exceção para data de vencimento nula")
        void deveLancarExcecaoParaVencimentoNulo() {

            assertThrows(IllegalArgumentException.class,
                    () -> calculadora.calcularValorComJuros(100.00, null, LocalDate.now()));
        }

        @Test
        @DisplayName("Deve lançar exceção para data atual nula")
        void deveLancarExcecaoParaDataAtualNula() {

            assertThrows(IllegalArgumentException.class,
                    () -> calculadora.calcularValorComJuros(100.00, LocalDate.now(), null));
        }
    }

    @Nested
    @DisplayName("Testes de Cenários Reais")
    class CenariosReais {

        @Test
        @DisplayName("Deve calcular juros para boleto vencido há 1 semana")
        void deveCalcularParaBoletoVencidoUmaSemana() {

            double valorOriginal = 850.00;
            LocalDate vencimento = LocalDate.now().minusWeeks(1);
            LocalDate hoje = LocalDate.now();


            double valorComJuros = calculadora.calcularValorComJuros(valorOriginal, vencimento, hoje);


            double multaEsperada = valorOriginal * 0.175;
            assertEquals(valorOriginal + multaEsperada, valorComJuros, 1.0);
        }

        @Test
        @DisplayName("Deve calcular juros para fatura atrasada 1 mês")
        void deveCalcularParaFaturaAtrasadaUmMes() {

            double valorOriginal = 2500.00;
            LocalDate vencimento = LocalDate.now().minusMonths(1);
            LocalDate hoje = LocalDate.now();


            double valorComJuros = calculadora.calcularValorComJuros(valorOriginal, vencimento, hoje);


            assertTrue(valorComJuros > valorOriginal * 1.5); // Mais que 50% de juros
        }
    }
}
