public class BlockedState implements AccountState {
    @Override
    public void deposit(Account account, double sum) {
        throw new IllegalStateException("Счет заблокирован");
    }

    @Override
    public void withdraw(Account account, double sum) {
        throw new IllegalStateException("Счет заблокирован");
    }

    @Override
    public AccountState block() {
        return this;
    }

    @Override
    public AccountState unblock() {
        return new OpenedState();
    }

    @Override
    public AccountState close() {
        return new ClosedState();
    }
}