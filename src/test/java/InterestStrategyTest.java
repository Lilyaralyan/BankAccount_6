import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InterestStrategyTest {
    @Test
    void тест_смены_стратегии_у_существующего_счета() {
        TimeSource timeSource = new TimeSource() {
            public LocalDateTime now() { return LocalDateTime.now(); }
        };

        RandomSource randomSource = new RandomSource() {
            public String generateId() { return "1"; }
        };

        TransactionRepository repo = new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        };

        // ВОТ ЗДЕСЬ ДОБАВЛЕНЫ tariff И status (было 7, стало 9 параметров)
        Account acc = new DebitAccount(
                "1", "Иван", new Money(1000, "RUB"),
                new NoFeePolicy(),
                new Tariff("Base"),
                new ClientStatus("Reg"),
                timeSource, randomSource, repo
        );

        acc.setInterestPolicy(new SimpleInterestPolicy());
        double simpleInterest = acc.applyInterest(365);

        acc.setInterestPolicy(new ProgressiveInterestPolicy());
        double progressiveInterest = acc.applyInterest(365);

        assertNotEquals(simpleInterest, progressiveInterest);
    }
}