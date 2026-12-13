public class MonthlyStatementStrategy implements StatementStrategy {
    @Override
    public String generate(Account account) {
        return "=== МЕСЯЧНАЯ ВЫПИСКА (Стратегия) ===\n" +
                "Счет: " + account.getNumber() + "\n" +
                "Операции за месяц\n" +
                "--- Конец выписки ---";
    }
}