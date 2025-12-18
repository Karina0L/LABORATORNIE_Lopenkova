package lab19;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Класс Event (упрощенный)
class Event {
    private String title;
    private LocalDate date;
    private List<String> participants;
    private String result;

    public Event(String title, LocalDate date) {
        this.title = title;
        this.date = date;
        this.participants = new ArrayList<>();
        this.result = "Не завершено";
    }

    public void addParticipant(String participant) {
        participants.add(participant);
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "Событие: " + title +
                ", Дата: " + date +
                ", Участники: " + String.join(", ", participants) +
                ", Результат: " + result;
    }
}

// Главный класс с работой с файлами
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Лабораторная работа: Запись в файл ===\n");

        // 1. Создаем коллекцию событий (как в предыдущей работе)
        List<Event> events = new ArrayList<>();

        Event event1 = new Event("Совещание", LocalDate.of(2024, 5, 15));
        event1.addParticipant("Иван");
        event1.addParticipant("Мария");
        event1.setResult("Обсудили проект");
        events.add(event1);

        Event event2 = new Event("Доставка", LocalDate.of(2024, 5, 16));
        event2.addParticipant("Курьер");
        event2.setResult("Доставлено успешно");
        events.add(event2);

        Event event3 = new Event("Оплата", LocalDate.of(2024, 5, 17));
        event3.addParticipant("Бухгалтер");
        events.add(event3);

        System.out.println("Создано " + events.size() + " события\n");

        // 2. Создаем директорию для хранения данных
        File directory = new File("event_data");

        if (!directory.exists()) {
            boolean created = directory.mkdir(); // Создаем директорию
            if (created) {
                System.out.println("Директория 'event_data' создана успешно");
            } else {
                System.out.println("Ошибка создания директории");
                return;
            }
        } else {
            System.out.println("Директория 'event_data' уже существует");
        }

        // Проверяем, что это действительно директория
        if (directory.exists() && directory.isDirectory()) {
            System.out.println("Директория доступна для записи\n");
        }

        // 3. Создаем файл в директории и записываем данные
        File file = new File(directory, "events.txt");

        try {
            // Создаем поток для записи в файл
            FileWriter writer = new FileWriter(file);

            System.out.println("Начинаем запись в файл...");

            // Записываем заголовок
            writer.write("=== Список событий ===\n\n");

            // Записываем каждое событие с новой строки
            for (Event event : events) {
                writer.write(event.toString() + "\n");
                writer.write("-".repeat(50) + "\n"); // Разделитель
            }

            // Закрываем поток
            writer.close();

            System.out.println("Запись в файл успешно завершена!");
            System.out.println("Файл сохранен: " + file.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }

        // 4. Выводим дополнительную информацию
        System.out.println("\n=== Проверка результата ===");
        System.out.println("1. Откройте папку 'event_data' в Проводнике");
        System.out.println("2. Найдите файл 'events.txt'");
        System.out.println("3. Откройте его в Блокноте или другом текстовом редакторе");
        System.out.println("\nРабота программы завершена!");
    }
}
