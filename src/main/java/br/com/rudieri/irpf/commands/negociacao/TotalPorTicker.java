package br.com.rudieri.irpf.commands.negociacao;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record TotalPorTicker(String ticker, int qtd, BigDecimal avgPrice, BigDecimal total) {



    public static TotalPorTicker mapFrom(Negocicao negocicao) {
        return new TotalPorTicker(negocicao.ticker(), negocicao.qtd(), negocicao.price(), negocicao.total());
    }

    public static TotalPorTicker  merge(TotalPorTicker t1, TotalPorTicker t2) {
        if (!Objects.equals(t1.ticker, t2.ticker)) {
            throw new IllegalArgumentException("Os tickers devem ser iguais. [ticker1 = " + t1.ticker + ", ticker2 = " + t2.ticker + "]");
        }
        return new TotalPorTicker(t1.ticker(), sumQtd(t1, t2), getAveragePrice(t1, t2), sumTotal(t1, t2));
    }

    private static int sumQtd(TotalPorTicker t1, TotalPorTicker t2) {
        return t1.qtd + t2.qtd();
    }
    private static BigDecimal getAveragePrice(TotalPorTicker t1, TotalPorTicker t2) {
        int qtdTotal = sumQtd(t1, t2);
        return t1.total.add(t2.total).divide(new BigDecimal(qtdTotal), RoundingMode.HALF_EVEN);
    }

    private static BigDecimal sumTotal(TotalPorTicker t1, TotalPorTicker t2) {
        return t1.total.add(t2.total);
    }
}
