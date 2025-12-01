package com.target.desafio.estoque;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Gerenciador de Estoque - Testes TDD")
class EstoqueGerenciadorTest {

    private EstoqueGerenciador gerenciador;

    @BeforeEach
    void setUp() throws IOException {
        gerenciador = new EstoqueGerenciador();
        gerenciador.carregarEstoqueInicial();
    }

    @Nested
    @DisplayName("Testes de Carregamento de Dados")
    class CarregamentoDados {

        @Test
        @DisplayName("Deve carregar produtos do arquivo JSON")
        void deveCarregarProdutosDoJSON() {

            assertNotNull(gerenciador.listarProdutos());
            assertEquals(5, gerenciador.listarProdutos().size());
        }

        @Test
        @DisplayName("Deve carregar estoque inicial corretamente")
        void deveCarregarEstoqueInicial() {

            assertEquals(150, gerenciador.consultarEstoque(101));
            assertEquals(75, gerenciador.consultarEstoque(102));
            assertEquals(200, gerenciador.consultarEstoque(103));
            assertEquals(320, gerenciador.consultarEstoque(104));
            assertEquals(90, gerenciador.consultarEstoque(105));
        }
    }

    @Nested
    @DisplayName("Testes de Entrada de Estoque")
    class EntradaEstoque {

        @Test
        @DisplayName("Deve adicionar quantidade ao estoque em entrada")
        void deveAdicionarQuantidadeNaEntrada() {

            int estoqueAntes = gerenciador.consultarEstoque(101);


            MovimentacaoEstoque mov = gerenciador.registrarMovimentacao(
                    101, TipoMovimentacao.ENTRADA, 50, "Compra de fornecedor"
            );


            assertNotNull(mov);
            assertEquals(estoqueAntes + 50, gerenciador.consultarEstoque(101));
        }

        @Test
        @DisplayName("Deve permitir múltiplas entradas no mesmo produto")
        void devePermitirMultiplasEntradas() {

            int estoqueInicial = gerenciador.consultarEstoque(102);


            gerenciador.registrarMovimentacao(102, TipoMovimentacao.ENTRADA, 25, "Compra 1");
            gerenciador.registrarMovimentacao(102, TipoMovimentacao.ENTRADA, 30, "Compra 2");


            assertEquals(estoqueInicial + 55, gerenciador.consultarEstoque(102));
        }
    }

    @Nested
    @DisplayName("Testes de Saída de Estoque")
    class SaidaEstoque {

        @Test
        @DisplayName("Deve subtrair quantidade do estoque em saída")
        void deveSubtrairQuantidadeNaSaida() {

            int estoqueAntes = gerenciador.consultarEstoque(103);


            MovimentacaoEstoque mov = gerenciador.registrarMovimentacao(
                    103, TipoMovimentacao.SAIDA, 50, "Venda para cliente"
            );


            assertNotNull(mov);
            assertEquals(estoqueAntes - 50, gerenciador.consultarEstoque(103));
        }

        @Test
        @DisplayName("Deve lançar exceção ao tentar saída maior que estoque disponível")
        void deveLancarExcecaoParaSaidaMaiorQueEstoque() {

            int estoqueDisponivel = gerenciador.consultarEstoque(105);


            assertThrows(IllegalStateException.class, () ->
                    gerenciador.registrarMovimentacao(
                            105, TipoMovimentacao.SAIDA, estoqueDisponivel + 1, "Venda"
                    )
            );
        }

        @Test
        @DisplayName("Deve permitir saída igual ao estoque disponível")
        void devePermitirSaidaIgualAoEstoque() {

            int estoqueTotal = gerenciador.consultarEstoque(102);


            gerenciador.registrarMovimentacao(102, TipoMovimentacao.SAIDA, estoqueTotal, "Venda total");


            assertEquals(0, gerenciador.consultarEstoque(102));
        }
    }

    @Nested
    @DisplayName("Testes de Validação")
    class Validacoes {

        @Test
        @DisplayName("Deve lançar exceção para produto inexistente")
        void deveLancarExcecaoParaProdutoInexistente() {

            assertThrows(IllegalArgumentException.class, () ->
                    gerenciador.registrarMovimentacao(999, TipoMovimentacao.ENTRADA, 10, "Teste")
            );
        }

        @Test
        @DisplayName("Deve retornar -1 para consulta de produto inexistente")
        void deveRetornarMenosUmParaProdutoInexistente() {

            int estoque = gerenciador.consultarEstoque(999);


            assertEquals(-1, estoque);
        }
    }

    @Nested
    @DisplayName("Testes de Histórico")
    class Historico {

        @Test
        @DisplayName("Deve manter histórico de movimentações")
        void deveManterHistoricoDeMovimentacoes() {

            gerenciador.registrarMovimentacao(101, TipoMovimentacao.ENTRADA, 20, "Entrada 1");
            gerenciador.registrarMovimentacao(101, TipoMovimentacao.SAIDA, 10, "Saída 1");
            gerenciador.registrarMovimentacao(102, TipoMovimentacao.ENTRADA, 15, "Entrada 2");


            List<MovimentacaoEstoque> historico = gerenciador.obterHistoricoMovimentacoes();
            assertNotNull(historico);
            assertEquals(3, historico.size());
        }

        @Test
        @DisplayName("Deve obter histórico por produto")
        void deveObterHistoricoPorProduto() {

            gerenciador.registrarMovimentacao(103, TipoMovimentacao.ENTRADA, 30, "Entrada 1");
            gerenciador.registrarMovimentacao(103, TipoMovimentacao.SAIDA, 20, "Saída 1");
            gerenciador.registrarMovimentacao(104, TipoMovimentacao.ENTRADA, 40, "Entrada 2");


            List<MovimentacaoEstoque> historicoProduto = gerenciador.obterHistoricoPorProduto(103);
            assertEquals(2, historicoProduto.size());
        }
    }

    @Test
    @DisplayName("Deve retornar estoque final atualizado após movimentação")
    void deveRetornarEstoqueFinalAposMovimentacao() {

        int estoqueInicial = gerenciador.consultarEstoque(104);


        MovimentacaoEstoque mov = gerenciador.registrarMovimentacao(
                104, TipoMovimentacao.ENTRADA, 100, "Reposição"
        );
        int estoqueFinal = gerenciador.consultarEstoque(104);


        assertEquals(estoqueInicial + 100, estoqueFinal);
    }
}
