public class AnnualStatementStrategy implements StatementStrategy {
    @Override
    public String generate(Account account) {
        return "=== ГОДОВАЯ ВЫПИСКА (Стратегия) ===\n" +
                "Счет: " + account.getNumber() + "\n" +
                "Операции за год\n" +
                "--- Годовая выписка завершена. С уважением, Банк ---";
    }
}