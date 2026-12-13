public abstract class StatementBuilder {

    public final String build(Account account) {
        String header = buildHeader(account);
        String body = buildBody(account);
        String footer = buildFooter(account);
        return header + "\n" + body + "\n" + footer;
    }

    protected abstract String buildHeader(Account account);
    protected abstract String buildBody(Account account);

    protected String buildFooter(Account account) {
        return "--- Конец выписки ---";
    }
}