package Level3Test;

import level1.Worker;
import level3.Serializer;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SerializerTest {
    @Test
    void exportShouldCreateJsonFile() {
        Worker worker = new Worker("Anna", "Garcia", 20);
        Serializer.export(worker);
        Path file = Path.of("json", "Worker.json");
        assertTrue(Files.exists(file));
    }
}
