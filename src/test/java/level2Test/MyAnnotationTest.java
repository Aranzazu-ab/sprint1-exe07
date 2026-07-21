package level2Test;

import level1.Worker;
import level2.MyAnnotation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyAnnotationTest {
    @Test
    public void workerShouldHaveMyAnnotation() {
        assertTrue(Worker.class.isAnnotationPresent(MyAnnotation.class));
    }

    @Test
    public void annotationShouldContainDirectory() {
        MyAnnotation annotation = Worker.class.getAnnotation(MyAnnotation.class);
        assertEquals("output", annotation.directory());
    }
}
