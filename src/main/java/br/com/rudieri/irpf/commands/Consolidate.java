package br.com.rudieri.irpf.commands;

import br.com.rudieri.irpf.commands.negociacao.Negocicao;
import br.com.rudieri.irpf.commands.negociacao.NegociacaoReaderB3;
import br.com.rudieri.irpf.commands.negociacao.TotalPorTicker;
import br.com.rudieri.irpf.commands.proventos.Provento;
import br.com.rudieri.irpf.commands.proventos.ProventosReaderB3;
import org.springframework.shell.core.command.annotation.Argument;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.CommandGroup;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@CommandGroup(name = "consolidate", prefix = "co", description = "Consolida os arquivos da B3 (negociação e proventos).")
public class Consolidate {

    @Command(name = "ne", description = "Consolida os arquivos de negociação, agrupando por ticker. (Um arquivo ou diretório)")
    public void consolidarNegociacoes(
            @Argument(index = 0)
            String sPath
    ) throws Exception {
        Path path = Paths.get(sPath);
        Map<String, Optional<TotalPorTicker>> totalPorTicker;
        if (Files.isRegularFile(path)) {
            if (!path.getFileName().toString().endsWith(".xlsx")) {
                throw new IllegalArgumentException("O arquivo informado não é um xlsx.");
            }
            totalPorTicker = agruparNegociacoes(Stream.of(path));
        } else {
            try (Stream<Path> stream = Files.list(path)) {
                totalPorTicker = agruparNegociacoes(stream.filter(f -> f.getFileName().toString().endsWith(".xlsx")));
            }
        }

        printNegocicaoAgrupada(totalPorTicker);
    }

    @Command(name = "pr", description = "Agrupa os proventos por tipo e ticker.")
    public void consolidarProventos(
            @Argument(index = 0, defaultValue = "Arquivo de proventos da B3 (xlsx)")
            String sPath
    ) throws Exception {
        Path path = Paths.get(sPath);
        if (!Files.isRegularFile(path) || !path.getFileName().toString().endsWith(".xlsx")) {
            throw new IllegalArgumentException("O arquivo informado não é um xlxs.");
        }

        Map<String, Optional<Provento>> agrupados = agruparProventos(Stream.of(path));
        printProventoAgrupado(agrupados);
    }


    private void printLine(TotalPorTicker tt) {
        System.out.printf("%s\t%d\t%f\t%f%n",
                tt.ticker(),
                tt.qtd(),
                tt.avgPrice(),
                tt.total()
        );
    }
    private void printLine(Provento pr) {
        System.out.printf("%s\t%s\t%s\t%f%n",
                pr.tipoProvento().name(),
                pr.ticker(),
                pr.nome(),
                pr.valor()
        );
    }

    private void printNegocicaoAgrupada(Map<String, Optional<TotalPorTicker>> totalPorTicker) {
        totalPorTicker.values()
                .stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .sorted(Comparator.comparing(TotalPorTicker::ticker))
                .forEach(this::printLine);
    }

    private void printProventoAgrupado(Map<String, Optional<Provento>> totalPorTicker) {
        totalPorTicker.values()
                .stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .sorted(Comparator.comparing(Provento::ticker))
                .forEach(this::printLine);
    }

    private Map<String, Optional<TotalPorTicker>> agruparNegociacoes(Stream<Path> xlsxPaths) {
        NegociacaoReaderB3 nr = new NegociacaoReaderB3();
        Stream<Negocicao> streamNegociacoes = xlsxPaths
                .peek(p -> System.out.println("Lendo o arquivo: " + p))
                .map(nr::lerXlsx)
                .flatMap(Collection::stream);


        return streamNegociacoes.map(TotalPorTicker::mapFrom)
                .collect(Collectors.groupingBy(TotalPorTicker::ticker, Collectors.reducing(TotalPorTicker::merge)));
    }

    private Map<String, Optional<Provento>> agruparProventos(Stream<Path> xlsxPaths) {
        ProventosReaderB3 pr = new ProventosReaderB3();
        Stream<Provento> streamNegociacoes = xlsxPaths
                .peek(p -> System.out.println("Lendo o arquivo: " + p))
                .map(pr::lerXlsx)
                .flatMap(Collection::stream);

        return streamNegociacoes
                .collect(Collectors.groupingBy(Provento::getGroup, Collectors.reducing(Provento::merge)));
    }
}
