public class ProgressiveInterestPolicy implements InterestPolicy {
    @Override
    public double accrue(double balance, int days) {
        double rate = (balance > 10000) ? 0.15 : 0.10;
        return balance * rate * (days / 365.0);
    }
}