package com.target.desafio.comissao;

/**
 * Calculadora de comissão seguindo regras de negócio:
 * - Vendas abaixo de R$100,00 não gera comissão
 * - Vendas abaixo de R$500,00 gera 1% de comissão
 * - A partir de R$500,00 gera 5% de comissão
 */
public class ComissaoCalculadora {

    private static final double LIMITE_SEM_COMISSAO = 100.00;
    private static final double LIMITE_COMISSAO_BAIXA = 500.00;
    private static final double TAXA_COMISSAO_BAIXA = 0.01; // 1%
    private static final double TAXA_COMISSAO_ALTA = 0.05; // 5%

    /**
     * Calcula a comissão baseada no valor da venda
     * 
     * @param valorVenda valor da venda em reais
     * @return valor da comissão em reais
     * @throws IllegalArgumentException se o valor for negativo
     */
    public double calcularComissao(double valorVenda) {
        if (valorVenda < 0) {
            throw new IllegalArgumentException("Valor da venda não pode ser negativo");
        }

        if (valorVenda <= LIMITE_SEM_COMISSAO) {
            return 0.0;
        } else if (valorVenda < LIMITE_COMISSAO_BAIXA) {
            return valorVenda * TAXA_COMISSAO_BAIXA;
        } else {
            return valorVenda * TAXA_COMISSAO_ALTA;
        }
    }
}
