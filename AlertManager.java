public class AlertManager {

    public String checkAlert(double power) {

        if (power > 1000) {
            return "High Energy Consumption!";
        }

        return "Normal Usage";
    }
}