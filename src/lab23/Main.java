package lab23;

import java.io.*;

// Класс, который можно сериализовать
class Event implements Serializable {
    private String name;
    private int participants;

    public Event(String name, int participants) {
        this.name = name;
        this.participants = participants;
    }

    public String toString() {
        return name + " (" + participants + " участников)";
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Создаем объект для сериализации...");

        // Создаем объект
        Event event = new Event("Конференция", 150);
        System.out.println("Объект создан: " + event);

        // Сериализуем в файл
        String fileName = "event.ser";

        try {
            // Создаем потоки для записи
            FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);

            // Записываем объект
            out.writeObject(event);

            // Закрываем потоки
            out.close();
            fileOut.close();

            System.out.println("Объект успешно сохранен в файл: " + fileName);

            // Проверяем размер файла
            File file = new File(fileName);
            System.out.println("Размер файла: " + file.length() + " байт");

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
