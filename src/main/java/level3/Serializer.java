package level3;

import level2.MyAnnotation;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

public class Serializer {
    public static void export(Object object) {
        Class<?> aClass = object.getClass();

        if (!aClass.isAnnotationPresent(MyAnnotation.class)) {
            throw new IllegalArgumentException(
                    "Class " + aClass.getSimpleName() + " isn't in @MyAnnotation");
        }

        MyAnnotation annotation = aClass.getAnnotation(MyAnnotation.class);
        String directory = annotation.directory();

        String json = createJson(object, aClass);
        writeToFile(directory, aClass.getSimpleName() + ".json", json);
    }

    private static String createJson(Object object, Class<?> aClass) {
        StringBuilder sb = new StringBuilder("{\n");
        boolean first = true;

        for (Field field : aClass.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);

                try {
                    if (!first) {
                        sb.append(",\n");
                    }
                    first = false;

                    sb.append("  \"")
                            .append(field.getName())
                            .append("\": ")
                            .append(formatValue(field.get(object)));

                } catch (IllegalAccessException exception) {
                    throw new RuntimeException("Field can't be read  " + field.getName(), exception);
                }
            }
        }
        sb.append("\n}");
        return sb.toString();
    }

    private static void writeToFile(String directory, String fileName, String content) {
        try {
            Path directoryPath = Path.of(directory); //crea la ruta
            Files.createDirectories(directoryPath);//revisa si ya existe, si no la crea

            Path completeFilePath = directoryPath.resolve(fileName);
            try (FileWriter writer = new FileWriter(completeFilePath.toFile())) {
                writer.write(content);
            } //al cerrar el bloque se cierra automaticamente File Writer y asi no se tiene que escribir writer.close()
            System.out.println("The JSON file was created in: " + completeFilePath); //completeFilePath.toAbsolutePath()) convierte ruta relativa en absoluta.
        } catch (IOException exception) {
            throw new RuntimeException("There was an error trying to write the JSON file", exception);
        }
    }
    /*
    writeToFile(
    "C:/Documentos/JSON",
    "persona.json",
    "{\"nombre\":\"Ana\"}"
);
     */

    private static String formatValue(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof String) {
            return "\"" + value + "\"";
        }
        return value.toString();
    }
}


