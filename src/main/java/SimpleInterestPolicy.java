public class SimpleInterestPolicy implements InterestPolicy {
    @Override
    public double accrue(double balance, int days) {
        return balance * 0.10 * (days / 365.0);
    }
}