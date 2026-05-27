package br.com.rudieri.irpf.commands.proventos;

import java.math.BigDecimal;

public record Provento(TipoProvento tipoProvento, String ticker, String nome, BigDecimal valor) {

    public String getGroup() {
        return tipoProvento.name() + "_" + ticker;
    }

    public Provento merge(Provento provento) {
        if (this.tipoProvento != provento.tipoProvento) {
            throw new IllegalArgumentException("Agrupamento inválido [" + this.tipoProvento + " x " + provento.tipoProvento + "]");
        }
        if (!this.ticker.equals(provento.ticker)) {
            throw new IllegalArgumentException("Agrupamento inválido [" + this.ticker + " x " + provento.ticker + "]");
        }
        return new  Provento(this.tipoProvento, this.ticker, this.nome, this.valor.add(provento.valor));
    }
}
