package com.target.desafio.estoque;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Movimentação de Estoque - Testes TDD")
class MovimentacaoEstoqueTest {

    @Test
    @DisplayName("Deve criar movimentação de entrada com ID único")
    void deveCriarMovimentacaoDeEntrada() {

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                101,
                TipoMovimentacao.ENTRADA,
                50,
                "Compra de fornecedor X"
        );


        assertNotNull(movimentacao);
        assertNotNull(movimentacao.getId());
        assertEquals(101, movimentacao.getCodigoProduto());
        assertEquals(TipoMovimentacao.ENTRADA, movimentacao.getTipo());
        assertEquals(50, movimentacao.getQuantidade());
        assertEquals("Compra de fornecedor X", movimentacao.getDescricao());
    }

    @Test
    @DisplayName("Deve criar movimentação de saída")
    void deveCriarMovimentacaoDeSaida() {

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                102,
                TipoMovimentacao.SAIDA,
                25,
                "Venda para cliente Y"
        );


        assertEquals(TipoMovimentacao.SAIDA, movimentacao.getTipo());
        assertEquals(25, movimentacao.getQuantidade());
    }

    @Test
    @DisplayName("Deve gerar IDs únicos para cada movimentação")
    void deveGerarIDsUnicos() {

        MovimentacaoEstoque mov1 = new MovimentacaoEstoque(101, TipoMovimentacao.ENTRADA, 10, "Teste 1");
        MovimentacaoEstoque mov2 = new MovimentacaoEstoque(101, TipoMovimentacao.ENTRADA, 10, "Teste 2");


        assertNotEquals(mov1.getId(), mov2.getId());
    }

    @Test
    @DisplayName("Deve lançar exceção para quantidade negativa")
    void deveLancarExcecaoParaQuantidadeNegativa() {

        assertThrows(IllegalArgumentException.class, () -> 
            new MovimentacaoEstoque(101, TipoMovimentacao.ENTRADA, -10, "Teste")
        );
    }

    @Test
    @DisplayName("Deve lançar exceção para quantidade zero")
    void deveLancarExcecaoParaQuantidadeZero() {

        assertThrows(IllegalArgumentException.class, () -> 
            new MovimentacaoEstoque(101, TipoMovimentacao.ENTRADA, 0, "Teste")
        );
    }

    @Test
    @DisplayName("Deve retornar string formatada da movimentação")
    void deveRetornarStringFormatada() {

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                101,
                TipoMovimentacao.ENTRADA,
                50,
                "Compra de fornecedor"
        );


        String toString = movimentacao.toString();


        assertTrue(toString.contains("101"));
        assertTrue(toString.contains("ENTRADA"));
        assertTrue(toString.contains("50"));
    }
}
