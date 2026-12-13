import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StatementStrategyTest {
    private Account createAccount() {
        return new DebitAccount("123", "Иван", new Money(1000, "RUB"), new NoFeePolicy(),
                new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        });
    }

    @Test
    void тест_смены_стратегии_выписки() {
        Account acc = createAccount();
        StatementContext context = new StatementContext();

        // 1. Месячная стратегия
        context.setStrategy(new MonthlyStatementStrategy());
        String monthly = context.generate(acc);
        assertTrue(monthly.contains("МЕСЯЧНАЯ"));

        // 2. Меняем на годовую
        context.setStrategy(new AnnualStatementStrategy());
        String annual = context.generate(acc);
        assertTrue(annual.contains("ГОДОВАЯ"));
        assertTrue(annual.contains("С уважением, Банк"));
    }
}