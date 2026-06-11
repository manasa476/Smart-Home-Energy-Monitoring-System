public class EnergyCalculator {

    public double calculatePower(double voltage, double current) {
        return voltage * current;
    }

    public double calculateEnergy(double power, double hours) {
        return (power / 1000.0) * hours;
    }
}