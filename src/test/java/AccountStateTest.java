import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AccountStateTest {
    private Account createAccount() {
        return new DebitAccount("1", "Иван", new Money(1000, "RUB"), new NoFeePolicy(),
                new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        });
    }

    @Test
    void тест_жизненного_цикла_счета() {
        Account acc = createAccount();

        acc.deposit(500);
        acc.withdraw(200);

        acc.block();
        assertThrows(IllegalStateException.class, () -> acc.deposit(100));

        acc.unblock();
        acc.deposit(100);

        acc.close();
        assertThrows(IllegalStateException.class, () -> acc.deposit(100));
    }
}