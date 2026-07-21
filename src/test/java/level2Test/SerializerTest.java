package level2Test;

import level1.Worker;
import level2.Serializer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SerializerTest {
    private final Path file = Path.of("output", "Worker.json");

    @AfterEach
    void cleanUp() throws IOException {
        Files.deleteIfExists(file);
    }

    @Test
    void exportShouldCreateJsonFileWithCorrectContent() throws IOException {
        Worker worker = new Worker("Ana", "Garcia", 20);
        Serializer.export(worker);
        assertTrue(Files.exists(file), "The JSON file should have been created");
        String content = Files.readString(file);
        assertTrue(content.contains("\"name\": \"Ana\""));
        assertTrue(content.contains("\"surname\": \"Garcia\""));
        assertTrue(content.contains("\"priceHour\": 20.0"));
    }
}
