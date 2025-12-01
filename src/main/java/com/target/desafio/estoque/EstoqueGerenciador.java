package com.target.desafio.estoque;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Gerenciador de estoque com controle de movimentações
 */
public class EstoqueGerenciador {

    private final Map<Integer, Produto> produtos;
    private final List<MovimentacaoEstoque> historicoMovimentacoes;
    private final Gson gson;

    public EstoqueGerenciador() {
        this.produtos = new HashMap<>();
        this.historicoMovimentacoes = new ArrayList<>();
        this.gson = new Gson();
    }

    /**
     * Carrega estoque inicial do arquivo JSON
     */
    public void carregarEstoqueInicial() throws IOException {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("estoque.json");
             InputStreamReader reader = new InputStreamReader(is)) {

            JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
            Type listType = new TypeToken<List<Produto>>(){}.getType();
            List<Produto> listaProdutos = gson.fromJson(jsonObject.get("estoque"), listType);

            for (Produto produto : listaProdutos) {
                produtos.put(produto.getCodigoProduto(), produto);
            }
        }
    }

    /**
     * Registra uma movimentação de estoque
     */
    public MovimentacaoEstoque registrarMovimentacao(int codigoProduto, TipoMovimentacao tipo,
                                                     int quantidade, String descricao) {
        Produto produto = produtos.get(codigoProduto);
        
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado: " + codigoProduto);
        }

        // Validar se há estoque suficiente para saída
        if (tipo == TipoMovimentacao.SAIDA && produto.getEstoque() < quantidade) {
            throw new IllegalStateException(
                    String.format("Estoque insuficiente. Disponível: %d, Solicitado: %d",
                            produto.getEstoque(), quantidade)
            );
        }

        // Criar movimentação
        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                codigoProduto, tipo, quantidade, descricao
        );

        // Atualizar estoque
        if (tipo == TipoMovimentacao.ENTRADA) {
            produto.setEstoque(produto.getEstoque() + quantidade);
        } else {
            produto.setEstoque(produto.getEstoque() - quantidade);
        }

        // Adicionar ao histórico
        historicoMovimentacoes.add(movimentacao);

        return movimentacao;
    }

    /**
     * Consulta o estoque atual de um produto
     */
    public int consultarEstoque(int codigoProduto) {
        Produto produto = produtos.get(codigoProduto);
        return produto != null ? produto.getEstoque() : -1;
    }

    /**
     * Lista todos os produtos
     */
    public List<Produto> listarProdutos() {
        return new ArrayList<>(produtos.values());
    }

    /**
     * Obtém histórico completo de movimentações
     */
    public List<MovimentacaoEstoque> obterHistoricoMovimentacoes() {
        return new ArrayList<>(historicoMovimentacoes);
    }

    /**
     * Obtém histórico de movimentações por produto
     */
    public List<MovimentacaoEstoque> obterHistoricoPorProduto(int codigoProduto) {
        return historicoMovimentacoes.stream()
                .filter(mov -> mov.getCodigoProduto() == codigoProduto)
                .collect(Collectors.toList());
    }

    /**
     * Obtém produto por código
     */
    public Produto obterProduto(int codigoProduto) {
        return produtos.get(codigoProduto);
    }
}
