public class OpenedState implements AccountState {
    @Override
    public void deposit(Account account, double sum) {
        account.depositInternal(sum);
    }

    @Override
    public void withdraw(Account account, double sum) {
        account.withdrawInternal(sum);
    }

    @Override
    public AccountState block() {
        return new BlockedState();
    }

    @Override
    public AccountState unblock() {
        throw new IllegalStateException("Счет уже открыт");
    }

    @Override
    public AccountState close() {
        return new ClosedState();
    }
}