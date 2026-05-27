package br.com.rudieri.irpf.commands.negociacao;

import br.com.rudieri.irpf.sheet.B3SheetReader;
import org.dhatim.fastexcel.reader.Row;

import java.math.BigDecimal;
import java.util.Map;

public class NegociacaoReaderB3 implements B3SheetReader<Negocicao> {



     public Negocicao mapToObject(Row row, Map<String, Integer> mapColumnIndexes) {
        int idxTicker = mapColumnIndexes.get("Código de Negociação");
        int idxQtd = mapColumnIndexes.get("Quantidade");
        int idxPrice =  mapColumnIndexes.get("Preço");
        int idxTotal = mapColumnIndexes.get("Valor");
        String ticker = row.getCell(idxTicker).asString().replaceAll("F$", "");
        int qtd = row.getCell(idxQtd).asNumber().intValue();
        BigDecimal price = row.getCell(idxPrice).asNumber();
        BigDecimal total = row.getCell(idxTotal).asNumber();
        return new Negocicao(ticker, qtd, price, total);
    }
}
