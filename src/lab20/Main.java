package lab20;

import java.io.*;

public class Main { public static void main(String[] args) {
        System.out.println("=== Чтение из файла ===\n");
        File file = new File("event_data/events.txt");
        if (!file.exists()) {
            System.out.println("Файл не найден: " + file.getAbsolutePath());
            System.out.println("Сначала запустите программу из 19-й лабораторной");
            return;
        }
        System.out.println("Файл найден: " + file.getAbsolutePath());
        System.out.println("Размер файла: " + file.length() + " байт\n");
        try {
            System.out.println("=== Начинаем чтение файла ===");

            FileReader fileReader = new FileReader(file);
            BufferedReader reader = new BufferedReader(fileReader);
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println("Строка " + lineNumber + ": " + line);
                lineNumber++;
            }
            reader.close();
            fileReader.close();
            System.out.println("\n=== Чтение файла завершено ===");
            System.out.println("Всего прочитано строк: " + (lineNumber - 1));
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: Файл не найден!");
            System.out.println("Подробнее: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
        System.out.println("\nПрограмма завершена успешно!");
    }
}