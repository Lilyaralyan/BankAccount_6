public class AnnualStatementBuilder extends StatementBuilder {
    @Override
    protected String buildHeader(Account account) {
        return "=== ГОДОВАЯ ВЫПИСКА ===\nСчет: " + account.getNumber();
    }

    @Override
    protected String buildBody(Account account) {
        return "Операции за год (список операций...)";
    }

    @Override
    protected String buildFooter(Account account) {
        return "--- Годовая выписка завершена. С уважением, Банк ---";
    }
}