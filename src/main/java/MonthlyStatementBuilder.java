public class MonthlyStatementBuilder extends StatementBuilder {
    @Override
    protected String buildHeader(Account account) {
        return "=== МЕСЯЧНАЯ ВЫПИСКА ===\nСчет: " + account.getNumber();
    }

    @Override
    protected String buildBody(Account account) {
        return "Операции за месяц (список операций...)";
    }
}