import java.io.FileWriter;
import java.io.IOException;

public class CsvLogger {

    public void save(String record) {

        try {
            FileWriter writer = new FileWriter("data/energy_log.csv", true);
            writer.write(record + "\n");
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}