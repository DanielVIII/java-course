package edu.dvgups.order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class LoggerService {

    private static final Path LOG_FILE = Paths.get("log.txt");

    public static void log(String message) {
        String text = message + System.lineSeparator();
        try {
            // Используем Files.writeString с APPEND, как требует методичка
            Files.writeString(
                    LOG_FILE,
                    text,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Ошибка записи в лог: " + e.getMessage());
        }
    }
}