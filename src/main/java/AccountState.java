public interface AccountState {
    void deposit(Account account, double sum);
    void withdraw(Account account, double sum);
    AccountState block();
    AccountState unblock();
    AccountState close();
}