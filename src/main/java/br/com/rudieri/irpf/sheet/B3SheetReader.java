package br.com.rudieri.irpf.sheet;

import org.dhatim.fastexcel.reader.Cell;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.dhatim.fastexcel.reader.Sheet;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public interface B3SheetReader<E> {
    E mapToObject(Row row, Map<String, Integer> mapColumnIndexes);


    default List<E> lerXlsx(Path file)  {

        try(InputStream in = Files.newInputStream(file); ReadableWorkbook wb = new ReadableWorkbook(in)) {
            Sheet firstSheet = wb.getFirstSheet();
            List<Row> rows = firstSheet.read();
            Row header = rows.getFirst();
            List<Row> rowsData = rows.subList(1, rows.size());
            Map<String, Integer> mapColumnIndexes = header.stream().collect(Collectors.toMap(Cell::asString, Cell::getColumnIndex));
            return rowsData.stream().map(row -> mapToObject(row, mapColumnIndexes)).filter(Objects::nonNull).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
