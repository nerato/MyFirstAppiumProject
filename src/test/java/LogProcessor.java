import java.io.*;

public class LogProcessor {
    private static final String APP_LOG_FILE = "app_log.txt";
    private static final String ERROR_LOG_FILE = "error_log.txt";

    public static void main(String[] args) {
        createAppLogFile();

        int errorCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(APP_LOG_FILE));
             PrintWriter errorWriter = new PrintWriter(new FileWriter(ERROR_LOG_FILE, true))) {
            String line;
            System.out.println("--- Чтение файла " + APP_LOG_FILE + " ---");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);

                if (line.contains("ERROR")) {
                    errorCount++;
                    errorWriter.println(line);
                    System.out.println(" -> Ошибка найдена и записана в '" + APP_LOG_FILE + "'");
                }
            }
            System.out.println("------------------------------------------");
        } catch (IOException e) {
            System.err.println("Произошла ошибка при работе с файлами: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("\nОбработка логов завершена.");
        System.out.println("Всего строк с 'ERROR' найдено и записано: " + errorCount);

    }

    private static void createAppLogFile() {
        String logContent =
                "[2025-07-15 10:00:01] INFO: Application started.\n" +
                        "[2025-07-15 10:00:05] DEBUG: User 'testuser' logged in.\n" +
                        "[2025-07-15 10:00:10] ERROR: NullPointerException occurred in module X.\n" +
                        "[2025-07-15 10:00:15] INFO: Data processed successfully.\n" +
                        "[2025-07-15 10:00:20] WARN: Deprecated feature used.\n" +
                        "[2025-07-15 10:00:25] ERROR: Connection refused to database.\n" +
                        "[2025-07-15 10:00:30] INFO: All tasks completed.";

        try (FileWriter writer = new FileWriter(APP_LOG_FILE)) {
            writer.write(logContent);
            System.out.println("Текстовый файл " + APP_LOG_FILE + " успешно создан/обновлен.");
        } catch (IOException e) {
            System.err.println("Ошибка при создании текстового файла: " + e.getMessage());
        }
    }
}
