public class CompoundInterestPolicy implements InterestPolicy {
    @Override
    public double accrue(double balance, int days) {
        double monthlyRate = 0.10 / 12;
        double months = days / 30.0;
        return balance * (Math.pow(1 + monthlyRate, months) - 1);
    }
}