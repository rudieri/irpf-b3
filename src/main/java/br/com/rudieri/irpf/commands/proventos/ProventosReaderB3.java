package br.com.rudieri.irpf.commands.proventos;

import br.com.rudieri.irpf.sheet.B3SheetReader;
import org.dhatim.fastexcel.reader.Row;

import java.math.BigDecimal;
import java.util.Map;

public class ProventosReaderB3 implements B3SheetReader<Provento> {



     public Provento mapToObject(Row row, Map<String, Integer> mapColumnIndexes) {
        int idxTicker = mapColumnIndexes.get("Produto");
        int idxTipo = mapColumnIndexes.get("Tipo de Evento");
        int idxTotal = mapColumnIndexes.get("Valor líquido");
        String ticker = produtoToTicker(row.getCell(idxTicker).asString());
        if (ticker.isEmpty()){
            return null;
        }
        String nome = produtoToNome(row.getCell(idxTicker).asString());
        TipoProvento tipo = TipoProvento.parse(row.getCell(idxTipo).asString());
        BigDecimal total = row.getCell(idxTotal).asNumber();
        return new Provento(tipo, ticker, nome, total);
    }

    private String produtoToTicker(String produto){
        return produto.replaceAll("^([^ ]+?)F? .*", "$1");
    }
    private String produtoToNome(String produto){
        return produto.replaceAll("^.+? ", "");
    }
}
