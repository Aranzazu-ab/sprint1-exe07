package level1Test;

import level1.Worker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class WorkerTest {

    @Test
    public void shouldThrowExceptionWhenIsNotAString(){
        ArrayException arrayException = new ArrayException();
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            arrayException.validateString();
        });
    }

}
