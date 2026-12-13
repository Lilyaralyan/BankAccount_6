import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StatementBuilderTest {
    private Account createAccount() {
        return new DebitAccount("123", "Иван", new Money(1000, "RUB"), new NoFeePolicy(),
                new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        });
    }

    @Test
    void тест_формирования_выписок() {
        Account acc = createAccount();

        StatementBuilder monthly = new MonthlyStatementBuilder();
        String monthlyResult = monthly.build(acc);
        assertTrue(monthlyResult.contains("МЕСЯЧНАЯ"));

        StatementBuilder annual = new AnnualStatementBuilder();
        String annualResult = annual.build(acc);
        assertTrue(annualResult.contains("ГОДОВАЯ"));
        assertTrue(annualResult.contains("С уважением, Банк"));
    }
}