package level1Test;

import level1.OnSiteWorker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OnSiteWorkerTest {
    OnSiteWorker worker = new OnSiteWorker("Ana", "Perez", 20);
    @Test
    void onsiteSalaryShouldIncludeGasoline() {
        assertEquals(400, worker.calculateSalary(10));
    }

    @Test
    void deprecatedMethodShouldReturnCompleteName() {
        assertEquals("Ana Perez", worker.completeWorkerName());
    }

}
