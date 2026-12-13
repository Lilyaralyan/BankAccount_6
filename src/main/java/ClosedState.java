public class ClosedState implements AccountState {
    @Override
    public void deposit(Account account, double sum) {
        throw new IllegalStateException("Счет закрыт");
    }

    @Override
    public void withdraw(Account account, double sum) {
        throw new IllegalStateException("Счет закрыт");
    }

    @Override
    public AccountState block() {
        return this;
    }

    @Override
    public AccountState unblock() {
        return this;
    }

    @Override
    public AccountState close() {
        return this;
    }
}