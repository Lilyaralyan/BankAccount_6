public class StatementContext {
    private StatementStrategy strategy;

    public void setStrategy(StatementStrategy strategy) {
        this.strategy = strategy;
    }

    public String generate(Account account) {
        if (strategy == null) {
            throw new IllegalStateException("Стратегия не задана");
        }
        return strategy.generate(account);
    }
}