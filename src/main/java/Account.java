import java.util.List;

public abstract class Account {
    private static int accountsOpened = 0;
    public static final double MIN_BALANCE = 100.0;

    private final String number;
    private final String owner;
    protected Money balance;
    private final String currency;
    private final FeePolicy feePolicy;
    private final Tariff tariff;
    private final ClientStatus status;

    private final TimeSource timeSource;
    private final RandomSource randomSource;
    private final TransactionRepository transactionRepository;

    private InterestPolicy interestPolicy;
    private AccountState state;

    protected Account(String number, String owner, Money balance,
                      FeePolicy feePolicy, Tariff tariff, ClientStatus status,
                      TimeSource timeSource, RandomSource randomSource, TransactionRepository transactionRepository) {
        if (number == null || number.isBlank()) throw new IllegalArgumentException("Номер счёта пуст");
        if (owner == null || owner.isBlank()) throw new IllegalArgumentException("Владелец пуст");
        if (balance == null || balance.getAmount() < 0) throw new IllegalArgumentException("Неверный баланс");
        if (feePolicy == null || tariff == null || status == null) throw new IllegalArgumentException("Политика/Тариф/Статус null");
        if (timeSource == null || randomSource == null || transactionRepository == null) throw new IllegalArgumentException("Зависимости не могут быть null");

        this.number = number;
        this.owner = owner;
        this.balance = balance;
        this.currency = balance.getCurrency();
        this.feePolicy = feePolicy;
        this.tariff = tariff;
        this.status = status;

        this.timeSource = timeSource;
        this.randomSource = randomSource;
        this.transactionRepository = transactionRepository;

        this.interestPolicy = new SimpleInterestPolicy();
        this.state = new OpenedState();
        accountsOpened++;
    }

    public abstract Money withdrawLimit();
    protected double maxNegativeBalance() { return 0; }

    public void deposit(double sum) { state.deposit(this, sum); }
    public void withdraw(double sum) { state.withdraw(this, sum); }
    public void block() { this.state = state.block(); }
    public void unblock() { this.state = state.unblock(); }
    public void close() { this.state = state.close(); }

    public void depositInternal(double sum) {
        if (sum <= 0) throw new IllegalArgumentException("Сумма операции должна быть строго больше нуля");
        Money toAdd = new Money(sum, currency);
        balance = balance.plus(toAdd);

        transactionRepository.save(new Transaction(
                randomSource.generateId(), Transaction.Type.DEPOSIT, toAdd, timeSource.now()));
    }

    public void withdrawInternal(double sum) {
        if (sum <= 0) throw new IllegalArgumentException("Сумма операции должна быть строго больше нуля");

        Money toSub = new Money(sum, currency);
        Money fee = feePolicy.fee(toSub);
        Money totalToSub = toSub.plus(fee);

        if (totalToSub.isGreaterThan(withdrawLimit())) {
            throw new IllegalStateException("Превышен лимит снятия");
        }
        if (balance.minus(totalToSub).getAmount() < -maxNegativeBalance()) {
            throw new IllegalStateException("Недостаточно средств для комиссии");
        }

        balance = balance.minus(totalToSub);

        transactionRepository.save(new Transaction(
                randomSource.generateId(), Transaction.Type.WITHDRAW, toSub, timeSource.now()));

        if (fee.getAmount() > 0) {
            transactionRepository.save(new Transaction(
                    randomSource.generateId(), Transaction.Type.FEE, fee, timeSource.now()));
        }
    }

    public void setInterestPolicy(InterestPolicy interestPolicy) {
        if (interestPolicy == null) throw new IllegalArgumentException("Стратегия не может быть null");
        this.interestPolicy = interestPolicy;
    }

    public double applyInterest(int days) {
        if (interestPolicy == null) {
            throw new IllegalStateException("Политика начисления процентов не задана");
        }
        double interestAmount = interestPolicy.accrue(balance.getAmount(), days);
        this.balance = this.balance.plus(new Money(interestAmount, this.balance.getCurrency()));
        return interestAmount;
    }

    public List<Transaction> getTransactions() { return transactionRepository.findAll(); }
    public Money getBalance() { return balance; }
    public String getNumber() { return number; }
    public String getCurrency() { return currency; }
}