package lab10;

// 1. Первый абстрактный класс (верхний уровень)
abstract class Event {
    protected String type;
    protected String date;
    protected int participants;

    //конструктор
    public Event(String type, String date, int participants) {
        this.type = type;
        this.date = date;
        this.participants = participants;
    }
    // Обычные методы - общая логика для всех объектов
    public void displayBasicInfo() {
        System.out.println("Тип события: " + type);
        System.out.println("Дата: " + date);
        System.out.println("Участников: " + participants);
    }
    public String getType() {
        return type;
    }

    // Абстрактные методы - должны быть реализованы в потомках
    public abstract void processResult();
    public abstract void calculateCost();
}

// 2. Второй абстрактный класс (промежуточный уровень)
abstract class SocialEvent extends Event {
    protected String location;
    protected String organizer;

    public SocialEvent(String type, String date, int participants,
                       String location, String organizer) {
        super(type, date, participants);
        this.location = location;
        this.organizer = organizer;
    }

    // Реализуем один абстрактный метод родителя
    @Override
    public void calculateCost() {
        double baseCost = participants * 50; // базовая стоимость
        System.out.println("Базовая стоимость мероприятия: " + baseCost + " руб.");
    }

    // Добавляем новый абстрактный метод
    public abstract void sendInvitations();

    // Обычный метод
    public void displayLocationInfo() {
        System.out.println("Место проведения: " + location);
        System.out.println("Организатор: " + organizer);
    }

    // Статический метод - общее действие
    public static void printEventRules() {
        System.out.println("=== Общие правила проведения мероприятий ===");
        System.out.println("1. Регистрация участников обязательна");
        System.out.println("2. Соблюдение временного регламента");
        System.out.println("3. Уважение к другим участникам");
    }
}

// 3. Конкретный класс (нижний уровень)
class Conference extends SocialEvent {
    private String theme;
    private int speakersCount;

    public Conference(String date, int participants, String location,
                      String organizer, String theme, int speakersCount) {
        super("Конференция", date, participants, location, organizer);
        this.theme = theme;
        this.speakersCount = speakersCount;
    }

    // Реализуем все оставшиеся абстрактные методы
    @Override
    public void processResult() {
        System.out.println("Обработка результатов конференции:");
        System.out.println("- Сбор отзывов участников");
        System.out.println("- Публикация материалов");
        System.out.println("- Рассылка сертификатов");
    }

    @Override
    public void sendInvitations() {
        System.out.println("Рассылка приглашений на конференцию:");
        System.out.println("- Email рассылка");
        System.out.println("- Приглашения спикерам: " + speakersCount);
        System.out.println("- Публикация в социальных сетях");
    }

    // Специфические методы
    public void conductConference() {
        System.out.println("Проведение конференции на тему: " + theme);
        System.out.println("Количество спикеров: " + speakersCount);
    }

    // Переопределяем метод расчета стоимости
    @Override
    public void calculateCost() {
        double baseCost = participants * 100; // повышенная стоимость для конференции
        double speakersCost = speakersCount * 500;
        double total = baseCost + speakersCost;
        System.out.println("Общая стоимость конференции: " + total + " руб.");
    }
}

// Еще один конкретный класс
class Wedding extends SocialEvent {
    private String brideName;
    private String groomName;
    private boolean hasPhotographer;

    public Wedding(String date, int participants, String location,
                   String organizer, String brideName, String groomName,
                   boolean hasPhotographer) {
        super("Свадьба", date, participants, location, organizer);
        this.brideName = brideName;
        this.groomName = groomName;
        this.hasPhotographer = hasPhotographer;
    }

    // Реализуем абстрактные методы
    @Override
    public void processResult() {
        System.out.println("Обработка результатов свадьбы:");
        System.out.println("- Сбор свадебных фотографий");
        System.out.println("- Благодарности гостям");
        System.out.println("- Отчет организатору");
    }

    @Override
    public void sendInvitations() {
        System.out.println("Рассылка свадебных приглашений:");
        System.out.println("- Именные приглашения для " + participants + " гостей");
        System.out.println("- Для: " + brideName + " и " + groomName);
    }

    // Специфические методы
    public void conductCeremony() {
        System.out.println("Проведение свадебной церемонии для " +
                brideName + " и " + groomName);
        if (hasPhotographer) {
            System.out.println("Фотосессия со свадебным фотографом");
        }
    }
}

// Главный класс для демонстрации
public class lab10 {
    public static void main(String[] args) {
        // Вызов статического метода
        SocialEvent.printEventRules();
        System.out.println();

        // Создание объектов конечных классов
        Conference conference = new Conference(
                "2024-12-15", 100, "Конференц-зал Отеля",
                "IT Company", "Искусственный интеллект", 5
        );

        Wedding wedding = new Wedding(
                "2024-08-20", 150, "Банкетный зал",
                "Свадебное агентство", "Анна", "Алексей", true
        );

        System.out.println("=== ДЕМОНСТРАЦИЯ КОНФЕРЕНЦИИ ===");
        // Вызов обычных методов
        conference.displayBasicInfo();
        conference.displayLocationInfo();

        // Вызов абстрактных методов (переопределенных)
        conference.processResult();
        conference.sendInvitations();
        conference.calculateCost();

        // Вызов специфического метода
        conference.conductConference();

        System.out.println("\n=== ДЕМОНСТРАЦИЯ СВАДЬБЫ ===");
        // Вызов обычных методов
        wedding.displayBasicInfo();
        wedding.displayLocationInfo();

        // Вызов абстрактных методов (переопределенных)
        wedding.processResult();
        wedding.sendInvitations();
        wedding.calculateCost();

        // Вызов специфического метода
        wedding.conductCeremony();

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ПОЛИМОРФИЗМА ===");
        // Работа через ссылки базового типа
        Event[] events = {conference, wedding};

        for (Event event : events) {
            System.out.println("\n--- Обработка через базовый класс: " + event.getType() + " ---");
            event.displayBasicInfo();
            event.processResult();
            event.calculateCost();
        }
    }
}