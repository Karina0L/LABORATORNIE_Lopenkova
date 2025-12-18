package lab12;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

// Абстрактный класс Event — основа полиморфизма
abstract class Event {
    protected String type;
    protected String date;
    protected List<String> participants;


    public Event(String type, String date, List<String> participants) {
        this.type = type;
        this.date = date;
        this.participants = participants;
    }

    // Абстрактный метод — будет реализован в каждом подклассе
    public abstract Map<String, Object> processResult();

    // Общий метод для вывода базовой информации
    public String getInfo() {
        return "Тип: " + type + ", Дата: " + date + ", Участников: " + participants.size();
    }
}

// Подкласс: Деловое событие
class BusinessEvent extends Event {
    private String topic;

    public BusinessEvent(String date, List<String> participants, String topic) {
        super("Деловое", date, participants);
        this.topic = topic;
    }

    @Override
    public Map<String, Object> processResult() {
        Map<String, Object> result = new HashMap<>();
        result.put("тип", type);
        result.put("дата", date);
        result.put("участников", participants.size());
        result.put("тема", topic);
        result.put("итог", "Приняты ключевые решения по стратегии");
        return result;
    }
}

// Подкласс: Социальное событие
class SocialEvent extends Event {
    private String venue;

    public SocialEvent(String date, List<String> participants, String venue) {
        super("Социальное", date, participants);
        this.venue = venue;
    }

    @Override
    public Map<String, Object> processResult() {
        Map<String, Object> result = new HashMap<>();
        result.put("тип", type);
        result.put("дата", date);
        result.put("участников", participants.size());
        result.put("место", venue);
        result.put("удовлетворённость", participants.size() > 30 ? "высокая" : "средняя");
        return result;
    }
}

// Подкласс: Корпоративное событие
class CorporateEvent extends Event {
    private double budget;

    public CorporateEvent(String date, List<String> participants, double budget) {
        super("Корпоративное", date, participants);
        this.budget = budget;
    }

    @Override
    public Map<String, Object> processResult() {
        Map<String, Object> result = new HashMap<>();
        double roi = (participants.size() * 500.0) / budget; // Условный расчёт ROI
        result.put("тип", type);
        result.put("дата", date);
        result.put("участников", participants.size());
        result.put("бюджет", budget);
        result.put("ROI (%)", String.format("%.2f", roi));
        return result;
    }
}

// Основной класс с методом main
public class lab12 {
    public static void main(String[] args) {
        // Создаём список событий разных типов
        List<Event> events = List.of(
                new BusinessEvent("2025-04-15", List.of("Анна", "Борис", "Виктор", "Галина"), "Развитие продукта"),
                new SocialEvent("2025-05-20", List.of("Мария", "Иван", "Ольга"), "Парк Горького"),
                new CorporateEvent("2025-06-10", List.of("Алексей", "Елена", "Дмитрий"), 60000.0)
        );
        // Единообразно обрабатываем все события
        for (Event event : events) {
            System.out.println(event.getInfo());
            System.out.println("Результат обработки: " + event.processResult());
            System.out.println("-".repeat(50));
        }
    }
}
