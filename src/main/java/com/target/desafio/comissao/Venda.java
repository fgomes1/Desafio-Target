package com.target.desafio.comissao;

/**
 * Classe modelo para representar uma venda
 */
public class Venda {
    private String vendedor;
    private double valor;

    public Venda() {
    }

    public Venda(String vendedor, double valor) {
        this.vendedor = vendedor;
        this.valor = valor;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return String.format("Venda{vendedor='%s', valor=R$%.2f}", vendedor, valor);
    }
}
