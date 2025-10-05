import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Database.generateDb();
//        Database.printDbContents();
        Database.readRecords(900_000, 50000).forEach(data -> System.out.println(data[0] + " " + data[1]));
//        Database.readAllRecords();
    }
}
