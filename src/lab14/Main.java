package lab14;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

// Абстрактный класс - нельзя создать его экземпляр напрямую
abstract class Event {
    protected String type;
    protected LocalDate date;
    protected List<String> participants;

    public Event(String type, LocalDate date, List<String> participants) {
        this.type = type;
        this.date = date;
        this.participants = participants;
    }

    // Абстрактный метод - должен быть реализован в наследнике
    public abstract void processResults();

    // Обычный метод - уже имеет реализацию
    public void displayInfo() {
        System.out.println("Событие: " + type + ", Дата: " + date +
                ", Участников: " + participants.size());
    }

    // Статический метод - вызывается через имя класса
    public static int countTotalParticipants(List<Event> events) {
        int count = 0;
        for (Event e : events) {
            count += e.participants.size();
        }
        return count;
    }
}

// Интерфейс - определяет контракт для классов
interface Resultable {
    // Методы, которые нужно реализовать
    void announceWinner(String winner);
    void saveResultToLog();

    // Default метод - можно использовать или переопределить
    default void showDefaultMessage() {
        System.out.println("Результаты обрабатываются...");
    }

    // Static метод - вызывается через имя интерфейса
    static String getFormatInfo() {
        return "Формат результатов v1.0";
    }
}

// Конкретный класс - реализует абстрактный класс и интерфейс
class SportsCompetition extends Event implements Resultable {
    private String sportType;
    private String winner;

    public SportsCompetition(String type, LocalDate date, List<String> participants, String sportType) {
        super(type, date, participants);
        this.sportType = sportType;
        this.winner = "не определен";
    }

    // Реализация абстрактного метода из Event
    @Override
    public void processResults() {
        System.out.println("Обработка результатов для " + sportType);
        if (!participants.isEmpty()) {
            winner = participants.get(0);
        }
    }

    // Реализация методов из интерфейса Resultable
    @Override
    public void announceWinner(String winner) {
        this.winner = winner;
        System.out.println("Победитель: " + winner);
    }

    @Override
    public void saveResultToLog() {
        System.out.println("Сохранено: " + sportType + " - " + winner);
    }

    // Переопределение default метода
    @Override
    public void showDefaultMessage() {
        System.out.println("Соревнование завершено! Результаты готовы.");
    }

    // Собственный метод этого класса
    public void startEvent() {
        System.out.println("Начало соревнования по " + sportType);
    }

    // Еще один собственный метод
    public void awardPrize() {
        System.out.println("Вручение приза победителю: " + winner);
    }
}

// Второй конкретный класс - для демонстрации полиморфизма
class Concert extends Event {
    private String artist;
    private int ticketPrice;

    public Concert(String type, LocalDate date, List<String> participants, String artist, int ticketPrice) {
        super(type, date, participants);
        this.artist = artist;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public void processResults() {
        System.out.println("Концерт " + artist + " завершен!");
        System.out.println("Выручка: " + (participants.size() * ticketPrice) + " руб.");
    }

    // Собственный метод
    public void playMusic() {
        System.out.println(artist + " исполняет музыкальную композицию");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ ПРИВЕДЕНИЯ ТИПОВ ===\n");

        // Создаем списки участников
        List<String> runners = Arrays.asList("Анна", "Борис", "Виктор");
        List<String> swimmers = Arrays.asList("Ольга", "Дмитрий", "Сергей", "Ирина");
        List<String> concertAttendees = Arrays.asList("Зритель1", "Зритель2", "Зритель3", "Зритель4", "Зритель5");

        // 1. ВОСХОДЯЩЕЕ ПРИВЕДЕНИЕ (Upcasting) - автоматическое
        System.out.println("1. ВОСХОДЯЩЕЕ ПРИВЕДЕНИЕ (Upcasting):");

        SportsCompetition running = new SportsCompetition(
                "Забег", LocalDate.of(2024, 5, 15), runners, "бегу"
        );

        // Автоматическое upcasting: SportsCompetition → Event
        Event event1 = running;  // Неявное приведение
        System.out.println("   Создан объект SportsCompetition, присвоен переменной Event");
        System.out.println("   Это безопасно и происходит автоматически");

        // Автоматическое upcasting: SportsCompetition → Resultable
        Resultable resultable1 = running;  // Неявное приведение к интерфейсу
        System.out.println("   Тот же объект присвоен переменной Resultable\n");

        // 2. ПОЛИМОРФИЗМ - работа через ссылки базового типа
        System.out.println("2. ПОЛИМОРФИЗМ:");

        Concert concert = new Concert(
                "Концерт", LocalDate.of(2024, 6, 20), concertAttendees, "Группа 'Рокеры'", 1500
        );

        // Массив событий разных типов
        Event[] events = new Event[3];
        events[0] = running;          // SportsCompetition как Event
        events[1] = concert;          // Concert как Event
        events[2] = new SportsCompetition(
                "Заплыв", LocalDate.of(2024, 6, 10), swimmers, "плаванию"
        );

        // Полиморфный вызов - один интерфейс, разное поведение
        for (int i = 0; i < events.length; i++) {
            System.out.print("   Событие " + (i+1) + ": ");
            events[i].processResults();  // Вызывается реализация соответствующего класса
        }
        System.out.println();

        // 3. НИСХОДЯЩЕЕ ПРИВЕДЕНИЕ (Downcasting) - с проверкой instanceof
        System.out.println("3. НИСХОДЯЩЕЕ ПРИВЕДЕНИЕ с проверкой instanceof:");

        for (Event event : events) {
            System.out.print("   Проверка " + event.type + ": ");

            // БЕЗОПАСНОЕ приведение с проверкой
            if (event instanceof SportsCompetition) {
                SportsCompetition sportEvent = (SportsCompetition) event;  // Явное приведение
                System.out.println("Это SportsCompetition!");
                sportEvent.awardPrize();  // Теперь доступны методы SportsCompetition
            } else if (event instanceof Concert) {
                Concert concertEvent = (Concert) event;  // Явное приведение
                System.out.println("Это Concert!");
                concertEvent.playMusic();  // Теперь доступны методы Concert
            } else {
                System.out.println("Неизвестный тип события");
            }
        }
        System.out.println();

        // 4. НИСХОДЯЩЕЕ ПРИВЕДЕНИЕ к интерфейсу
        System.out.println("4. ПРИВЕДЕНИЕ К ИНТЕРФЕЙСУ:");

        Event someEvent = running;  // Upcasting

        if (someEvent instanceof Resultable) {
            Resultable res = (Resultable) someEvent;  // Downcasting к интерфейсу
            System.out.println("   Объект реализует Resultable");
            res.announceWinner("Новый победитель");
            res.showDefaultMessage();  // Вызов default метода
        }
        System.out.println();

        // 5. ОПАСНОЕ ПРИВЕДЕНИЕ БЕЗ ПРОВЕРКИ (ClassCastException)
        System.out.println("5. ОПАСНОЕ ПРИВЕДЕНИЕ (приведет к ошибке):");

        try {
            System.out.println("   Попытка неправильного приведения...");
            // Создаем Concert и пытаемся привести к SportsCompetition
            Event wrongEvent = new Concert(
                    "Концерт", LocalDate.now(), concertAttendees, "Певец", 1000
            );

            // ЭТО ВЫЗОВЕТ ClassCastException!
            SportsCompetition wrongCast = (SportsCompetition) wrongEvent;
            wrongCast.startEvent();  // Эта строка не выполнится
        } catch (ClassCastException e) {
            System.out.println("   ОШИБКА: " + e.getClass().getSimpleName());
            System.out.println("   Сообщение: " + e.getMessage());
            System.out.println("   Нельзя привести Concert к SportsCompetition!");
        }
        System.out.println();

        // 6. ПРИМЕНЕНИЕ OPERATOR instanceof В СЛОЖНЫХ УСЛОВИЯХ
        System.out.println("6. ПРОВЕРКА НЕСКОЛЬКИХ ТИПОВ:");

        Object[] objects = {
                running,
                concert,
                "Просто строка",
                42,
                new SportsCompetition("Чемпионат", LocalDate.now(), swimmers, "теннису")
        };

        for (Object obj : objects) {
            System.out.print("   " + obj.getClass().getSimpleName() + " -> ");

            if (obj instanceof Event) {
                System.out.print("Это Event, ");
                if (obj instanceof SportsCompetition) {
                    System.out.println("конкретно SportsCompetition");
                } else if (obj instanceof Concert) {
                    System.out.println("конкретно Concert");
                }
            } else if (obj instanceof Resultable) {
                System.out.println("Это Resultable (но не Event)");
            } else {
                System.out.println("Это не Event и не Resultable");
            }
        }
        System.out.println();

        // 7. СТАТИЧЕСКИЕ МЕТОДЫ И ПРИВЕДЕНИЕ
        System.out.println("7. СТАТИЧЕСКИЕ МЕТОДЫ:");
        System.out.println("   " + Resultable.getFormatInfo());
        System.out.println("   Всего участников: " +
                Event.countTotalParticipants(Arrays.asList(events)));

        System.out.println("\n=== ВЫВОДЫ ===");
        System.out.println("• Upcasting (восходящее) - автоматическое, всегда безопасно");
        System.out.println("• Downcasting (нисходящее) - требует явного приведения");
        System.out.println("• Всегда используйте instanceof перед downcasting");
        System.out.println("• Без проверки возможна ClassCastException");
        System.out.println("• Полиморфизм позволяет работать с разными типами через общий интерфейс");
    }
}