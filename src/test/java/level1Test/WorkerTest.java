package level1Test;

import level1.Worker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class WorkerTest {

    @Test
    void calculateSalaryShouldReturnCorrectSalary() {
        Worker worker = new Worker("Ana", "Perez", 20);
        assertEquals(200, worker.calculateSalary(10));
    }


    @Test
    void shouldThrowExceptionWhenNameIsBlank() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Worker("", "Perez", 20)
        );
    }

    @Test
    void shouldThrowExceptionWhenSurnameIsBlank() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Worker("Ana", "", 20)
        );
    }

    @Test
    void shouldThrowExceptionWhenNameIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Worker(null, "Perez", 20)
        );
    }

    @Test
    void shouldThrowExceptionWhenSurnameIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Worker("Ana", null, 20)
        );
    }

    @Test
    void shouldThrowExceptionWhenPriceHourIsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Worker("Ana", "Perez", -5)
        );
    }

    @Test
    void shouldThrowExceptionWhenHoursWorkedAreNegative() {
        Worker worker = new Worker("Ana", "Perez", 20);
        assertThrows(
                IllegalArgumentException.class,
                () -> worker.calculateSalary(-3)
        );
    }

}
