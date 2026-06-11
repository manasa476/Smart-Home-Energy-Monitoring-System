public class Main {

    public static void main(String[] args) {

        SensorSimulator sensor = new SensorSimulator();
        EnergyCalculator calculator = new EnergyCalculator();
        CostCalculator costCalculator = new CostCalculator();
        AlertManager alertManager = new AlertManager();
        CsvLogger logger = new CsvLogger();
        Dashboard dashboard = new Dashboard();

        while (true) {

            double voltage = sensor.getVoltage();
            double current = sensor.getCurrent();

            double power = calculator.calculatePower(voltage, current);
            double energy = calculator.calculateEnergy(power, 1);
            double cost = costCalculator.calculateCost(energy);

            String status = alertManager.checkAlert(power);

            String display =
                    "Voltage : " + voltage + " V" +
                    "<br>Current : " + String.format("%.2f", current) + " A" +
                    "<br>Power : " + String.format("%.2f", power) + " W" +
                    "<br>Energy : " + String.format("%.2f", energy) + " kWh" +
                    "<br>Cost : ₹" + String.format("%.2f", cost) +
                    "<br>Status : " + status;

            dashboard.update(display);

            logger.save(
                    voltage + "," +
                    current + "," +
                    power + "," +
                    energy + "," +
                    cost + "," +
                    status
            );

            System.out.println("-------------------------");
            System.out.println(display.replace("<br>", "\n"));

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}