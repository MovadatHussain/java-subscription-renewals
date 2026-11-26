import java.nio.file.*;
import java.math.*;
import java.time.*;
import java.util.*;

class Main {
    static String[] fields(String row, int count) {
        String[] values = row.split(",", -1);
        if (values.length != count) throw new IllegalArgumentException("unexpected column count: " + row);
        for (int i = 0; i < values.length; i++) {
            values[i] = values[i].strip();
            if (values[i].isEmpty()) throw new IllegalArgumentException("empty field: " + row);
        }
        return values;
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("usage: java Main.java input.txt");
        var rows = Files.readAllLines(Path.of(args[0]));
        for (String row : rows) {
            var f = fields(row, 3);
            LocalDate start = LocalDate.parse(f[1]), asOf = LocalDate.parse(f[2]);
            if (asOf.isBefore(start)) throw new IllegalArgumentException("as-of precedes start");
            long months = java.time.temporal.ChronoUnit.MONTHS.between(YearMonth.from(start), YearMonth.from(asOf));
            LocalDate next = start.plusMonths(months);
            if (!next.isAfter(asOf)) next = start.plusMonths(months + 1);
            System.out.println(f[0] + "," + next);
        }
    }
}
