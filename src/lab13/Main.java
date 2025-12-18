package lab13;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

abstract class Event {
    protected String type;
    protected LocalDate date;
    protected List<String> participants;

    public Event(String type, LocalDate date, List<String> participants) {
        this.type = type;
        this.date = date;
        this.participants = participants;
    }

    public abstract void processResults();

    public void displayInfo() {
        System.out.println("Событие: " + type);
        System.out.println("Дата: " + date);
        System.out.println("Участники: " + participants);
    }

    public static int countTotalParticipants(List<Event> events) {
        int count = 0;
        for (Event e : events) {
            count += e.participants.size();
        }
        return count;
    }
}

interface Resultable {
    void announceWinner(String winner);
    void saveResultToLog();
    default void showDefaultMessage() {
        System.out.println("Результаты обрабатываются...");
    }
    static String getFormatInfo() {
        return "Формат результатов v1.0";
    }
}
class SportsCompetition extends Event implements Resultable {
    private String sportType;
    private String winner;

    public SportsCompetition(String type, LocalDate date, List<String> participants, String sportType) {
        super(type, date, participants);
        this.sportType = sportType;
        this.winner = "не определен";
    }
    @Override
    public void processResults() {
        System.out.println("Обработка результатов для " + sportType);
        if (!participants.isEmpty()) {
            winner = participants.get(0);
        }
    }
    @Override
    public void announceWinner(String winner) {
        this.winner = winner;
        System.out.println("Победитель: " + winner);
    }

    @Override
    public void saveResultToLog() {
        System.out.println("Сохранено: " + sportType + " - " + winner);
    }
    @Override
    public void showDefaultMessage() {
        System.out.println("Соревнование завершено!");
    }
    public void startEvent() {
        System.out.println("Начало соревнования по " + sportType);
    }
}

public class Main {
    public static void main(String[] args) {
        // Создаем участников
        List<String> runners = Arrays.asList("Анна", "Борис", "Виктор");
        List<String> swimmers = Arrays.asList("Ольга", "Дмитрий", "Сергей");
        SportsCompetition running = new SportsCompetition(
                "Забег",
                LocalDate.of(2024, 5, 15),
                runners,
                "бегу"
        );
        Event event = running;
        Resultable result = running;

        System.out.println("=== Работа с объектом через разные ссылки ===");

        System.out.println("\n1. Через SportsCompetition:");
        running.displayInfo();
        running.startEvent();
        running.processResults();
        running.announceWinner("Анна");

        System.out.println("\n2. Через Event:");
        event.displayInfo();
        event.processResults(); // полиморфизм

        System.out.println("\n3. Через Resultable:");
        result.announceWinner("Борис");
        result.saveResultToLog();
        result.showDefaultMessage();

        System.out.println("\n4. Статические методы:");
        System.out.println(Resultable.getFormatInfo());
        SportsCompetition swimming = new SportsCompetition(
                "Заплыв",
                LocalDate.of(2024, 6, 10),
                swimmers,
                "плаванию"
        );

        System.out.println("\n=== Демонстрация полиморфизма ===");
        Event[] events = {running, swimming};

        for (Event e : events) {
            System.out.println("\nОбработка события:");
            e.processResults();
        }

        System.out.println("\nВсего участников: " +
                Event.countTotalParticipants(Arrays.asList(events)));
    }
}