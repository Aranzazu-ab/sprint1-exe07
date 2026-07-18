package level1Test;

import level1.OnLineWorker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OnLineWorkerTest {
    @Test
    void onlineSalaryShouldIncludeInternetRate() {
        OnLineWorker worker = new OnLineWorker("Ana", "Perez", 20);
        assertEquals(300, worker.calculateSalary(10));
    }
}
