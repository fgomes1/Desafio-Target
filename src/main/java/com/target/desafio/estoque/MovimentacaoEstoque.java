package com.target.desafio.estoque;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Representa uma movimentação de estoque
 */
public class MovimentacaoEstoque {
    
    private final String id;
    private final int codigoProduto;
    private final TipoMovimentacao tipo;
    private final int quantidade;
    private final String descricao;
    private final LocalDateTime dataHora;

    public MovimentacaoEstoque(int codigoProduto, TipoMovimentacao tipo, 
                              int quantidade, String descricao) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        this.id = UUID.randomUUID().toString();
        this.codigoProduto = codigoProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public int getCodigoProduto() {
        return codigoProduto;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("Movimentação [ID: %s, Produto: %d, Tipo: %s, Qtd: %d, Data: %s, Descrição: %s]",
                id.substring(0, 8), codigoProduto, tipo, quantidade, 
                dataHora.format(formatter), descricao);
    }
}
