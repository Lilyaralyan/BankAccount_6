public class TransferCommand implements Command {
    private final Account from;
    private final Account to;
    private final double amount;

    public TransferCommand(Account from, Account to, double amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public void execute() {
        from.withdraw(amount);
        to.deposit(amount);
    }

    @Override
    public void undo() {
        from.depositInternal(amount);
        to.withdrawInternal(amount);
    }
}