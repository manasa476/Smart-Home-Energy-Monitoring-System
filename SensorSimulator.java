import java.util.Random;

public class SensorSimulator {

    Random random = new Random();

    public double getVoltage() {
        return 220 + random.nextInt(20);
    }

    public double getCurrent() {
        return 1 + random.nextDouble() * 4;
    }
}
