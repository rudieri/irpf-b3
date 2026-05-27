package br.com.rudieri.irpf.commands.proventos;

import java.util.stream.Stream;

public enum TipoProvento {
    DIVIDENDO("Dividendo"),
    JCP("Juros Sobre Capital Próprio"),
    RENDIMENTO("Rendimento"),
    JUROS("Juros"),
    ;
    private final String[] strings;

    TipoProvento(String... strings) {
        this.strings = strings;
    }

    public static TipoProvento parse(String string) {
        for (TipoProvento tp : TipoProvento.values()) {
            if(Stream.of(tp.strings).anyMatch(s -> s.equalsIgnoreCase(string))) {
                return tp;
            }
        }
        throw new IllegalArgumentException("Tipo de provento não mapeado: " + string);
    }
}
