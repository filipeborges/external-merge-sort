import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Database {
    private static final String COL1 = "ID";
    private static final String COL2 = "Name";
    private static final String DB_NAME = "database.db";
    private static final int DB_SIZE = 1_000_000;

    private Database() {
    }

    public static void printDbContents() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(DB_NAME), StandardCharsets.UTF_8)) {
            reader.lines().forEach(System.out::println);
        }
    }

    // This method is to simulate heap OutOfMemory error
    public static List<String[]> readAllRecords() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(DB_NAME), StandardCharsets.UTF_8)) {
            return buildRecordData(reader.lines());
        }
    }

    public static List<String[]> readRecords(long offset, int limit) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(DB_NAME), StandardCharsets.UTF_8)) {
            return buildRecordData(reader.lines().skip(offset).limit(limit));
        }
    }

    private static List<String[]> buildRecordData(Stream<String> linesStream) {
        return linesStream.map(line -> line.split(",")).collect(Collectors.toList());
    }

    public static void generateDb() throws IOException {
        var file = Path.of(DB_NAME);
        Files.deleteIfExists(file);
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(buildHeaders());
            for (int i = 1; i <= DB_SIZE; i++) {
                writer.write(buildRandomRecord(i));
            }
        }
    }

    private static String buildHeaders() {
        return String.format("%s,%s\n", COL1, COL2);
    }

    private static String buildRandomRecord(int idValue) {
        return String.format("%d,%s\n", idValue, buildRandomStringValue());
    }

    private static String buildRandomStringValue() {
        var firstRandomLetter = Character.forDigit(ThreadLocalRandom.current().nextInt(10, 36), 36);
        var secondRandomLetter = Character.forDigit(ThreadLocalRandom.current().nextInt(10, 36), 36);
        return String.format(
                "%c%c%c%c%c%c%c",
                firstRandomLetter,
                firstRandomLetter,
                firstRandomLetter,
                firstRandomLetter,
                firstRandomLetter,
                firstRandomLetter,
                secondRandomLetter
        );
    }

}
