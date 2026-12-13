import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    private Account createAccount() {
        return new DebitAccount("1", "Иван", new Money(1000, "RUB"), new NoFeePolicy(),
                new Tariff("Base"), new ClientStatus("Reg"),
                () -> LocalDateTime.now(), () -> "1", new TransactionRepository() {
            public void save(Transaction t) {}
            public List<Transaction> findAll() { return new ArrayList<>(); }
        });
    }

    @Test
    void тест_выполнения_и_отмены_команд() {
        Account acc = createAccount();
        CommandHistory history = new CommandHistory();

        // 1. Пополнение на 500
        history.push(new DepositCommand(acc, 500));
        assertEquals(1500, acc.getBalance().getAmount());

        // 2. Снятие 200
        history.push(new WithdrawCommand(acc, 200));
        assertEquals(1300, acc.getBalance().getAmount());

        // 3. Отмена последнего действия (снятия)
        history.undoLast();
        assertEquals(1500, acc.getBalance().getAmount());

        // 4. Отмена пополнения
        history.undoLast();
        assertEquals(1000, acc.getBalance().getAmount());
    }
}