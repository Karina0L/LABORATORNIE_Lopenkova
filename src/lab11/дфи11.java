package lab11;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

// Родительский класс
class Event {
    private String type;        // Тип события
    private LocalDate date;     // Дата
    private List<String> participants = new LinkedList<>(); // Участники
    private String status;

    // Конструктор
    public Event(String type, LocalDate date) {
        setType(type);
        this.date = date;
        this.status = "Новое";
    }

    // Геттеры
    public String getType() { return type; }
    public LocalDate getDate() { return date; }
    public String getStatus() { return status; }
    public List<String> getParticipants() { return participants; }

    // Сеттеры с проверкой
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            System.out.println("Ошибка: тип не может быть пустым");
            return;
        }
        this.type = type;
    }

    public void setDate(LocalDate date) {
        if (date != null) {
            this.date = date;
        }
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Добавить участника
    public void addParticipant(String name) {
        if (name != null && !name.trim().isEmpty()) {
            participants.add(name);
        }
    }

    // Обработать событие
    public void process() {
        System.out.println("Обрабатывается событие: " + type);
        status = "Обработано";
    }

    // Показать информацию
    public void showInfo() {
        System.out.println("=== " + type + " ===");
        System.out.println("Дата: " + date);
        System.out.println("Участники: " + participants);
        System.out.println("Статус: " + status);
    }

    @Override
    public String toString() {
        return type + " (" + date + ") - " + status + " - Участников: " + participants.size();
    }
}

// Класс наследник от Event
class BusinessEvent extends Event {
    private String agenda;  // Повестка дня

    public BusinessEvent(String type, LocalDate date, String agenda) {
        super(type, date);
        this.agenda = agenda;
    }

    public String getAgenda() { return agenda; }

    // Переопределение метода
    @Override
    public void process() {
        System.out.println("Проводим деловое событие: " + getType());
        System.out.println("Повестка: " + agenda);
        setStatus("Проведено");
    }

    // Свой метод
    public void makeDecision() {
        System.out.println("Принимаем решение по: " + agenda);
    }

    @Override
    public String toString() {
        return "[Бизнес] " + super.toString() + " - Повестка: " + agenda;
    }
}

// Наследуемый класс от EVENT
class EntertainmentEvent extends Event {
    private String location;  // Место проведения

    public EntertainmentEvent(String type, LocalDate date, String location) {
        super(type, date);
        this.location = location;
    }

    public String getLocation() { return location; }

    // Переопределение метода
    @Override
    public void process() {
        System.out.println("Проводим развлекательное событие в " + location);
        setStatus("Завершено");
    }

    // Свой метод
    public void haveFun() {
        System.out.println("Веселимся в " + location + "!");
    }

    @Override
    public String toString() {
        return "[Развлечение] " + super.toString() + " - Место: " + location;
    }
}

// Главный класс
public class дфи11 {
    public static void main(String[] args) {
        // 1. Создаем список и добавляем 5-7 объектов
        System.out.println("=== 1. СОЗДАЕМ СПИСОК И ДОБАВЛЯЕМ ОБЪЕКТЫ ===");
        LinkedList<Event> events = new LinkedList<>();

        // Используем add() и addFirst() / addLast() для разнообразия
        events.add(new BusinessEvent("Совещание", LocalDate.of(2024, 12, 10), "План на год"));
        events.add(new EntertainmentEvent("Вечеринка", LocalDate.of(2024, 12, 15), "Клуб 'Звезда'"));
        events.addLast(new BusinessEvent("Презентация", LocalDate.of(2024, 12, 20), "Новый продукт"));
        events.addFirst(new EntertainmentEvent("Концерт", LocalDate.of(2024, 11, 25), "Концертный зал"));
        events.add(new BusinessEvent("Тренинг", LocalDate.of(2024, 12, 5), "Обучение персонала"));
        events.addLast(new EntertainmentEvent("Кино", LocalDate.of(2024, 12, 8), "Кинотеатр 'Мир'"));
        events.addFirst(new BusinessEvent("Встреча", LocalDate.of(2024, 11, 30), "Обсуждение проекта"));

        // Добавляем участников некоторым событиям
        events.get(0).addParticipant("Иван");
        events.get(0).addParticipant("Мария");
        events.get(1).addParticipant("Анна");
        events.get(1).addParticipant("Петр");
        events.get(1).addParticipant("Ольга");

        // 2. Выводим весь список в консоль
        System.out.println("\n=== 2. ВЕСЬ СПИСОК СОБЫТИЙ ===");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }

        // 3. Добавляем элемент в начало и в конец
        System.out.println("\n=== 3. ДОБАВЛЯЕМ ЭЛЕМЕНТЫ В НАЧАЛО И КОНЕЦ ===");
        events.addFirst(new EntertainmentEvent("Выставка", LocalDate.of(2024, 11, 28), "Музей искусств"));
        events.addLast(new BusinessEvent("Семинар", LocalDate.of(2024, 12, 25), "Инновационные технологии"));

        System.out.println("Список после добавления:");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }

        // 4. Удаляем первый и последний элементы
        System.out.println("\n=== 4. УДАЛЯЕМ ПЕРВЫЙ И ПОСЛЕДНИЙ ЭЛЕМЕНТЫ ===");
        Event removedFirst = events.removeFirst();
        Event removedLast = events.removeLast();
        System.out.println("Удален первый: " + removedFirst);
        System.out.println("Удален последний: " + removedLast);

        System.out.println("Список после удаления:");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }

        // 5. Получаем первый и последний элементы без удаления
        System.out.println("\n=== 5. ПОЛУЧАЕМ ПЕРВЫЙ И ПОСЛЕДНИЙ ЭЛЕМЕНТЫ ===");
        Event firstElement = events.getFirst();
        Event lastElement = events.getLast();
        System.out.println("Первый элемент: " + firstElement);
        System.out.println("Последний элемент: " + lastElement);

        // 6. Находим первый элемент, удовлетворяющий условию
        System.out.println("\n=== 6. ПОИСК ПЕРВОГО БИЗНЕС-СОБЫТИЯ ===");
        Event firstBusinessEvent = events.stream()
                .filter(event -> event instanceof BusinessEvent)
                .findFirst()
                .orElse(null);

        if (firstBusinessEvent != null) {
            System.out.println("Найден первый бизнес-ивент: " + firstBusinessEvent);
        }

        // 7. Удаляем все элементы, удовлетворяющие условию
        System.out.println("\n=== 7. УДАЛЯЕМ ВСЕ РАЗВЛЕКАТЕЛЬНЫЕ СОБЫТИЯ ===");
        Iterator<Event> iterator = events.iterator();
        int removedCount = 0;

        while (iterator.hasNext()) {
            Event event = iterator.next();
            if (event instanceof EntertainmentEvent) {
                System.out.println("Удаляем: " + event);
                iterator.remove();
                removedCount++;
            }
        }
        System.out.println("Удалено развлекательных событий: " + removedCount);

        System.out.println("Список после удаления развлекательных событий:");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }

        // 8. Проверяем, пуст ли список и выводим размер
        System.out.println("\n=== 8. ПРОВЕРКА СОСТОЯНИЯ СПИСКА ===");
        System.out.println("Список пуст: " + events.isEmpty());
        System.out.println("Размер списка: " + events.size());

        // Демонстрация работы с событиями
        System.out.println("\n=== ДЕМОНСТРАЦИЯ РАБОТЫ СОБЫТИЙ ===");
        if (!events.isEmpty()) {
            events.getFirst().process();
            if (events.getFirst() instanceof BusinessEvent) {
                ((BusinessEvent) events.getFirst()).makeDecision();
            }
        }
    }
}