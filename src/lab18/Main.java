package lab18;

import java.util.ArrayList;

// ENUM из 17-й работы (упрощенный)
enum EventType {
    MEETING(1, "Встреча"),
    DELIVERY(2, "Доставка"),
    PAYMENT(3, "Оплата");

    private final int id;
    private final String name;

    EventType(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Класс Event из 17-й работы (упрощенный)
class Event {
    private String title;
    private EventType type;

    public Event(String title, EventType type) {
        this.title = title;
        this.type = type;
    }

    public EventType getType() {
        return type;
    }

    @Override
    public String toString() {
        return title + " (" + type.getName() + ")";
    }
}

// ОБОБЩЕННЫЙ КЛАСС для 18-й работы
// T extends Event - может хранить только Event или его наследников
class EventContainer<T extends Event> {
    private ArrayList<T> events; // Храним несколько событий

    // Конструктор принимает один объект типа T
    public EventContainer(T event) {
        events = new ArrayList<>();
        events.add(event);
        System.out.println("Добавлено событие: " + event);
    }

    // Обычный метод
    public void showInfo() {
        System.out.println("В контейнере " + events.size() + " событие(ий)");
    }

    // Метод с параметром типа T
    public void addEvent(T newEvent) {
        events.add(newEvent);
        System.out.println("Добавлено новое событие: " + newEvent);
    }

    // Метод для вывода всех событий
    public void printAll() {
        System.out.println("=== Все события ===");
        for (T event : events) {
            System.out.println(" - " + event);
        }
    }
}

// Главный класс
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Работа с обобщенным классом ===\n");

        // Создаем события разных типов
        Event event1 = new Event("Совещание", EventType.MEETING);
        Event event2 = new Event("Доставка пиццы", EventType.DELIVERY);
        Event event3 = new Event("Оплата заказа", EventType.PAYMENT);

        // Создаем контейнеры
        System.out.println("Создаем контейнеры:");
        EventContainer<Event> container1 = new EventContainer<>(event1);
        EventContainer<Event> container2 = new EventContainer<>(event2);

        // Используем методы
        container1.showInfo();

        // Добавляем еще события
        System.out.println("\nДобавляем события:");
        container1.addEvent(event3);
        container1.addEvent(event2);

        // Выводим все события
        container1.printAll();

        // Проверяем типобезопасность
        System.out.println("\n=== Проверка типобезопасности ===");

        // Это скомпилируется - EventContainer может хранить только Event
        EventContainer<Event> safeContainer = new EventContainer<>(event1);

        // Это НЕ скомпилируется (раскомментировать для проверки):
        // EventContainer<String> errorContainer = new EventContainer<>("Ошибка");
        // EventContainer<Integer> errorContainer2 = new EventContainer<>(123);

        System.out.println("\nПрограмма завершена успешно!");
    }
}
