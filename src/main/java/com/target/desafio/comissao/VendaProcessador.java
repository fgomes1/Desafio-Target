package com.target.desafio.comissao;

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
 * Processador de vendas que carrega dados do JSON e calcula comissões
 */
public class VendaProcessador {

    private final ComissaoCalculadora calculadora;
    private final Gson gson;
    private List<Venda> vendas;

    public VendaProcessador() {
        this.calculadora = new ComissaoCalculadora();
        this.gson = new Gson();
    }

    /**
     * Carrega vendas do arquivo JSON
     */
    public List<Venda> carregarVendas() throws IOException {
        if (vendas != null) {
            return vendas;
        }

        try (InputStream is = getClass().getClassLoader().getResourceAsStream("vendas.json");
             InputStreamReader reader = new InputStreamReader(is)) {

            JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);
            Type listType = new TypeToken<List<Venda>>(){}.getType();
            vendas = gson.fromJson(jsonObject.get("vendas"), listType);

            return vendas;
        }
    }

    /**
     * Agrupa vendas por vendedor
     */
    public Map<String, List<Venda>> agruparVendasPorVendedor() throws IOException {
        List<Venda> todasVendas = carregarVendas();
        
        return todasVendas.stream()
                .collect(Collectors.groupingBy(Venda::getVendedor));
    }

    /**
     * Calcula comissões totais por vendedor
     */
    public Map<String, Double> calcularComissoesPorVendedor() throws IOException {
        Map<String, List<Venda>> vendasPorVendedor = agruparVendasPorVendedor();
        Map<String, Double> comissoesPorVendedor = new LinkedHashMap<>();

        for (Map.Entry<String, List<Venda>> entry : vendasPorVendedor.entrySet()) {
            String vendedor = entry.getKey();
            List<Venda> vendasDoVendedor = entry.getValue();

            double comissaoTotal = vendasDoVendedor.stream()
                    .mapToDouble(venda -> calculadora.calcularComissao(venda.getValor()))
                    .sum();

            comissoesPorVendedor.put(vendedor, comissaoTotal);
        }

        return comissoesPorVendedor;
    }

    /**
     * Gera relatório formatado de comissões
     */
    public String gerarRelatorioComissoes() throws IOException {
        Map<String, Double> comissoes = calcularComissoesPorVendedor();
        StringBuilder relatorio = new StringBuilder();

        relatorio.append("=".repeat(60)).append("\n");
        relatorio.append("           RELATÓRIO DE COMISSÕES DE VENDAS\n");
        relatorio.append("=".repeat(60)).append("\n\n");

        comissoes.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    relatorio.append(String.format("%-25s R$ %,10.2f\n", 
                            entry.getKey() + ":", entry.getValue()));
                });

        relatorio.append("\n").append("=".repeat(60)).append("\n");
        double total = comissoes.values().stream().mapToDouble(Double::doubleValue).sum();
        relatorio.append(String.format("%-25s R$ %,10.2f\n", "TOTAL GERAL:", total));
        relatorio.append("=".repeat(60)).append("\n");

        return relatorio.toString();
    }
}
