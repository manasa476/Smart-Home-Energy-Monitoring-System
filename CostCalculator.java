public class CostCalculator {

    private final double RATE = 8.0;

    public double calculateCost(double energy) {
        return energy * RATE;
    }
}
