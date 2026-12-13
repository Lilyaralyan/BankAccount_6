public class ArrestedState implements AccountState {
    @Override
    public void deposit(Account account, double sum) {
        account.depositInternal(sum);
    }

    @Override
    public void withdraw(Account account, double sum) {
        throw new IllegalStateException("Счет арестован, снятие запрещено");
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