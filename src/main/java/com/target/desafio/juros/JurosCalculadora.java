package com.target.desafio.juros;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Calculadora de juros para pagamentos em atraso
 * Taxa de juros: 2,5% ao dia
 */
public class JurosCalculadora {

    private static final double TAXA_JUROS_DIA = 0.025; // 2,5% ao dia

    /**
     * Calcula o número de dias em atraso
     * 
     * @param dataVencimento data de vencimento do pagamento
     * @param dataAtual      data atual para referência
     * @return número de dias em atraso (0 se não estiver vencido)
     */
    public long calcularDiasAtraso(LocalDate dataVencimento, LocalDate dataAtual) {
        if (dataAtual.isBefore(dataVencimento) || dataAtual.isEqual(dataVencimento)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(dataVencimento, dataAtual);
    }

    /**
     * Calcula o valor total com juros aplicados
     * 
     * @param valorOriginal  valor original da dívida
     * @param dataVencimento data de vencimento
     * @param dataAtual      data atual para cálculo
     * @return valor total com juros aplicados
     * @throws IllegalArgumentException se os parâmetros forem inválidos
     */
    public double calcularValorComJuros(double valorOriginal, LocalDate dataVencimento,
            LocalDate dataAtual) {
        // Validações
        if (valorOriginal < 0) {
            throw new IllegalArgumentException("Valor original não pode ser negativo");
        }
        if (dataVencimento == null) {
            throw new IllegalArgumentException("Data de vencimento não pode ser nula");
        }
        if (dataAtual == null) {
            throw new IllegalArgumentException("Data atual não pode ser nula");
        }

        // Calcular dias em atraso
        long diasAtraso = calcularDiasAtraso(dataVencimento, dataAtual);

        // Se não houver atraso, retornar valor original
        if (diasAtraso == 0) {
            return valorOriginal;
        }

        // Calcular multa (2,5% por dia)
        double percentualMulta = diasAtraso * TAXA_JUROS_DIA;
        double valorMulta = valorOriginal * percentualMulta;

        return valorOriginal + valorMulta;
    }

    /**
     * Calcula apenas o valor dos juros
     * 
     * @param valorOriginal  valor original
     * @param dataVencimento data de vencimento
     * @param dataAtual      data atual
     * @return valor dos juros aplicados
     */
    public double calcularJuros(double valorOriginal, LocalDate dataVencimento,
            LocalDate dataAtual) {
        double valorTotal = calcularValorComJuros(valorOriginal, dataVencimento, dataAtual);
        return valorTotal - valorOriginal;
    }

    /**
     * Obtém a taxa de juros diária
     */
    public double getTaxaJurosDia() {
        return TAXA_JUROS_DIA;
    }
}
