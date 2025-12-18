package lab17;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
enum EventType {
    MEETING(1, "Встреча", true),
    DELIVERY(2, "Доставка", true),
    PAYMENT(3, "Оплата", true);

    private final int id;
    private final String description;
    private final boolean canChange;

    // Конструктор
    EventType(int id, String description, boolean canChange) {
        this.id = id;
        this.description = description;
        this.canChange = canChange;
    }

    // Геттеры
    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean canChange() {
        return canChange;
    }

    // Метод с логикой: проверка, можно ли сменить тип
    public boolean canChangeTo(EventType newType) {
        if (!this.canChange || !newType.canChange()) {
            return false;
        }
        // Дополнительные правила перехода
        return !(this == PAYMENT && newType == MEETING);
    }

    @Override
    public String toString() {
        return description + " (ID: " + id + ")";
    }
}

// Класс события
class Event {
    private String name;
    private LocalDate date;
    private List<String> participants;
    private String result;
    private EventType type;

    // Конструктор
    public Event(String name, LocalDate date, EventType type) {
        this.name = name;
        this.date = date;
        this.type = type;
        this.participants = new ArrayList<>();
        this.result = "Не завершено";
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public LocalDate getDate() {
        return date;
    }

    public EventType getType() {
        return type;
    }

    public String getResult() {
        return result;
    }

    public List<String> getParticipants() {
        return new ArrayList<>(participants);
    }

    // Метод для смены типа события
    public boolean changeType(EventType newType) {
        if (type.canChangeTo(newType)) {
            this.type = newType;
            System.out.println("Тип события изменен с " + type + " на " + newType);
            return true;
        } else {
            System.out.println("Нельзя изменить тип с " + type + " на " + newType);
            return false;
        }
    }

    // Добавить участника
    public void addParticipant(String participant) {
        participants.add(participant);
    }

    // Установить результат
    public void setResult(String result) {
        this.result = result;
    }

    // Метод для удобного вывода
    public String getInfo() {
        return String.format("Событие: %s\nТип: %s\nДата: %s\nУчастники: %s\nРезультат: %s",
                name, type, date, String.join(", ", participants), result);
    }

    @Override
    public String toString() {
        return name + " [" + type + "]";
    }
}

// Основной класс
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы с событиями ===\n");

        // Создаем события разных типов
        Event event1 = new Event("Совещание по проекту",
                LocalDate.of(2024, 5, 15),
                EventType.MEETING);
        event1.addParticipant("Иван");
        event1.addParticipant("Мария");
        event1.setResult("Приняты ключевые решения");

        Event event2 = new Event("Доставка оборудования",
                LocalDate.now(),
                EventType.DELIVERY);
        event2.addParticipant("Курьер");

        Event event3 = new Event("Оплата услуг",
                LocalDate.of(2024, 5, 20),
                EventType.PAYMENT);
        event3.setResult("Оплата проведена успешно");

        // Выводим информацию о событиях
        System.out.println("Созданные события:");
        System.out.println(event1.getInfo());
        System.out.println("\n" + event2.getInfo());
        System.out.println("\n" + event3.getInfo());

        // Демонстрируем смену типов
        System.out.println("\n=== Демонстрация смены типов ===");

        // Пытаемся изменить тип события
        System.out.println("\nПопытка изменить встречу на доставку:");
        event1.changeType(EventType.DELIVERY);

        System.out.println("\nПопытка изменить оплату на встречу:");
        event3.changeType(EventType.MEETING);

        System.out.println("\nПопытка изменить доставку на оплату:");
        event2.changeType(EventType.PAYMENT);

        // Выводим итоговую информацию
        System.out.println("\n=== Итоговое состояние событий ===");
        System.out.println(event1);
        System.out.println(event2);
        System.out.println(event3);

        // Дополнительная демонстрация возможностей enum
        System.out.println("\n=== Информация о типах событий ===");
        for (EventType type : EventType.values()) {
            System.out.println(type + ", можно изменять: " + type.canChange());
        }
    }
}