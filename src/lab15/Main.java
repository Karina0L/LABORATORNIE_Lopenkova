package lab15;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ВНЕШНИЙ КЛАСС - основная сущность "Событие"
 */
class Event {
    private String type;
    private LocalDate date;
    private List<Participant> participants;
    private String status;

    // Конструктор внешнего класса
    public Event(String type, LocalDate date) {
        this.type = type;
        this.date = date;
        this.participants = new ArrayList<>();
        this.status = "Запланировано";
        System.out.println("Создано событие: " + type + " на " + date);
    }

    // 1. ВНУТРЕННИЙ КЛАСС (inner class) - логически связан с конкретным экземпляром Event
    public class Participant {
        private String name;
        private int participantId; // Конфликт имен - во внешнем классе тоже есть id
        private String role;

        // Конструктор внутреннего класса
        public Participant(String name, int participantId, String role) {
            this.name = name;
            this.participantId = participantId;
            this.role = role;
            // Внутренний класс имеет доступ к полям внешнего класса
            participants.add(this); // Добавляем себя в список участников события
            System.out.println("Добавлен участник " + name + " в событие " + Event.this.type);

            // Пример разрешения конфликта имен через OuterClass.this
            System.out.println("ID участника: " + this.participantId +
                    ", статус события: " + Event.this.status);
        }

        public void displayInfo() {
            System.out.println("Участник: " + name + ", Роль: " + role);
            // Внутренний класс может напрямую обращаться к методам внешнего класса
            System.out.println("Событие: " + Event.this.getType());
            System.out.println("Дата события: " + Event.this.getDate());
        }

        // Метод, использующий поле внешнего класса
        public void changeEventStatus(String newStatus) {
            // Прямой доступ к приватному полю внешнего класса
            Event.this.status = newStatus;
            System.out.println("Статус события изменен участником " + name + " на: " + newStatus);
        }
    }

    // 2. СТАТИЧЕСКИЙ ВЛОЖЕННЫЙ КЛАСС - не зависит от экземпляра внешнего класса
    public static class EventAnalyzer {
        private static int totalEventsAnalyzed = 0;

        // Статический метод - работает без экземпляра внешнего класса
        public static void analyzeEvents(List<Event> events) {
            System.out.println("\n=== АНАЛИЗ СОБЫТИЙ ===");
            System.out.println("Всего событий: " + events.size());

            for (Event event : events) {
                System.out.println("- " + event.type + " (" + event.date + ")");
            }
            totalEventsAnalyzed += events.size();
        }

        // НЕстатический метод статического вложенного класса
        public void showStats() {
            System.out.println("\n=== СТАТИСТИКА ===");
            System.out.println("Проанализировано событий: " + totalEventsAnalyzed);
            // Нельзя обратиться к нестатическим полям внешнего класса:
            // System.out.println(type); // ОШИБКА!
            // System.out.println(this.type); // ОШИБКА!
            // System.out.println(Event.this.type); // ОШИБКА!
        }

        // Статический класс может иметь статические методы
        public static int getTotalAnalyzed() {
            return totalEventsAnalyzed;
        }
    }

    // 3. ЛОКАЛЬНЫЙ ВНУТРЕННИЙ КЛАСС - определен внутри метода
    public void processResults() {
        System.out.println("\n=== ОБРАБОТКА РЕЗУЛЬТАТОВ СВОБЫТИЯ: " + type + " ===");

        // Локальный класс внутри метода
        class ResultProcessor {
            private String processorName;

            public ResultProcessor(String name) {
                this.processorName = name;
            }

            public void process() {
                System.out.println("Обработчик " + processorName + " начинает работу...");
                System.out.println("Событие: " + type); // Имеет доступ к полям внешнего класса
                System.out.println("Участников: " + participants.size());

                // Может менять статус события
                status = "Результаты обработаны";
                System.out.println("Новый статус: " + status);
            }
        }

        // Создание и использование локального класса
        ResultProcessor processor = new ResultProcessor("Основной обработчик");
        processor.process();
    }

    // Методы внешнего класса
    public void addParticipant(String name, int id, String role) {
        // Создание внутреннего класса из метода внешнего класса
        Participant participant = new Participant(name, id, role);
    }

    public void displayEventInfo() {
        System.out.println("\n=== ИНФОРМАЦИЯ О СОБЫТИИ ===");
        System.out.println("Тип: " + type);
        System.out.println("Дата: " + date);
        System.out.println("Статус: " + status);
        System.out.println("Количество участников: " + participants.size());

        // Отображение информации об участниках
        if (!participants.isEmpty()) {
            System.out.println("Участники:");
            for (Participant p : participants) {
                System.out.println("  - " + p.name + " (" + p.role + ")");
            }
        }
    }

    // 4. АНОНИМНЫЙ ВНУТРЕННИЙ КЛАСС - для демонстрации
    public interface ResultHandler {
        void handleResults();
    }

    public void setResultHandler() {
        // Создание анонимного класса
        ResultHandler handler = new ResultHandler() {
            @Override
            public void handleResults() {
                System.out.println("Анонимный обработчик результатов для события: " + type);
                System.out.println("Дата: " + date);
                status = "Завершено (обработано анонимным классом)";
            }

            // Дополнительный метод (будет доступен только внутри анонимного класса)
            public void additionalMethod() {
                System.out.println("Дополнительная обработка");
            }
        };

        handler.handleResults();
        // handler.additionalMethod(); // ОШИБКА - метод не объявлен в интерфейсе
    }

    // Геттеры
    public String getType() {
        return type;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public String getStatus() {
        return status;
    }
}

/**
 * КЛАСС ДЛЯ ДЕМОНСТРАЦИИ РАБОТЫ С ВНЕШНИМИ КЛАССАМИ
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ ВЛОЖЕННЫХ КЛАССОВ ===\n");

        // 1. СОЗДАНИЕ ОБЪЕКТОВ ВНЕШНЕГО КЛАССА
        System.out.println("1. СОЗДАНИЕ СОБЫТИЙ:");
        Event sportsEvent = new Event("Спортивное соревнование", LocalDate.of(2024, 6, 15));
        Event concertEvent = new Event("Музыкальный концерт", LocalDate.of(2024, 7, 20));

        // 2. РАБОТА С ВНУТРЕННИМ КЛАССОМ
        System.out.println("\n2. ДОБАВЛЕНИЕ УЧАСТНИКОВ (Внутренний класс):");

        // Способ 1: Через метод внешнего класса
        sportsEvent.addParticipant("Анна Иванова", 1, "Спортсмен");
        sportsEvent.addParticipant("Петр Сидоров", 2, "Судья");

        // Способ 2: Непосредственное создание внутреннего класса
        Event.Participant participant1 = sportsEvent.new Participant("Мария Петрова", 3, "Тренер");
        Event.Participant participant2 = concertEvent.new Participant("Группа 'Рокеры'", 1, "Исполнитель");

        // Вызов методов внутреннего класса
        System.out.println("\n3. ВЫЗОВ МЕТОДОВ ВНУТРЕННЕГО КЛАССА:");
        participant1.displayInfo();
        participant2.displayInfo();

        // Внутренний класс изменяет состояние внешнего класса
        participant1.changeEventStatus("В процессе");

        // 3. РАБОТА СО СТАТИЧЕСКИМ ВЛОЖЕННЫМ КЛАССОМ
        System.out.println("\n4. РАБОТА СО СТАТИЧЕСКИМ ВЛОЖЕННЫМ КЛАССОМ:");

        // Вызов статического метода без создания экземпляра
        List<Event> events = Arrays.asList(sportsEvent, concertEvent);
        Event.EventAnalyzer.analyzeEvents(events);

        // Создание объекта статического вложенного класса
        Event.EventAnalyzer analyzer = new Event.EventAnalyzer();
        analyzer.showStats();

        // Вызов статического метода через имя класса
        System.out.println("Всего проанализировано: " + Event.EventAnalyzer.getTotalAnalyzed());

        // 4. ДЕМОНСТРАЦИЯ РАЗЛИЧИЙ ДОСТУПА
        System.out.println("\n5. РАЗЛИЧИЯ ДОСТУПА ИЗ РАЗНЫХ ТИПОВ КЛАССОВ:");

        System.out.println("Из внутреннего класса можно:");
        System.out.println("- Обращаться к приватным полям внешнего класса");
        System.out.println("- Вызывать методы внешнего класса");
        System.out.println("- Изменять состояние внешнего класса");

        System.out.println("\nИз статического вложенного класса можно:");
        System.out.println("- Работать только со статическими полями внешнего класса");
        System.out.println("- Использовать статические методы внешнего класса");
        System.out.println("- Нельзя обращаться к нестатическим полям/методам внешнего класса");

        // 5. ВЫЗОВ МЕТОДА С ЛОКАЛЬНЫМ КЛАССОМ
        System.out.println("\n6. ЛОКАЛЬНЫЙ КЛАСС В МЕТОДЕ:");
        sportsEvent.processResults();

        // 6. ИСПОЛЬЗОВАНИЕ АНОНИМНОГО КЛАССА
        System.out.println("\n7. АНОНИМНЫЙ ВНУТРЕННИЙ КЛАСС:");
        concertEvent.setResultHandler();

        // 7. ОТОБРАЖЕНИЕ ИНФОРМАЦИИ
        System.out.println("\n8. ИТОГОВАЯ ИНФОРМАЦИЯ:");
        sportsEvent.displayEventInfo();
        System.out.println();
        concertEvent.displayEventInfo();

        // 8. ДОПОЛНИТЕЛЬНЫЙ ПРИМЕР - СОЗДАНИЕ ВНУТРЕННЕГО КЛАССА ИЗВНЕ
        System.out.println("\n9. СОЗДАНИЕ ВНУТРЕННЕГО КЛАССА ВНЕ ВНЕШНЕГО КЛАССА:");

        // Правильный способ - через экземпляр внешнего класса
        Event conference = new Event("Научная конференция", LocalDate.of(2024, 9, 10));
        Event.Participant speaker = conference.new Participant("Доктор Смит", 1, "Докладчик");

        // Неправильный способ (вызовет ошибку компиляции):
        // Event.Participant wrong = new Event.Participant("Имя", 1, "Роль"); // ОШИБКА!

        System.out.println("\n=== ВЫВОДЫ ===");
        System.out.println("• Внутренние классы имеют доступ к полям/методам внешнего класса");
        System.out.println("• Статические вложенные классы независимы от экземпляров внешнего класса");
        System.out.println("• OuterClass.this разрешает конфликты имен");
        System.out.println("• Вложенные классы улучшают инкапсуляцию и структуру кода");
        System.out.println("• Локальные и анонимные классы полезны для одноразовых задач");
    }
}