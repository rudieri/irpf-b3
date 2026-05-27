package br.com.rudieri.irpf.commands.negociacao;

import java.math.BigDecimal;

public record Negocicao(String ticker, int qtd, BigDecimal price, BigDecimal total) {


}
