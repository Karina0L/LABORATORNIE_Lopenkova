package lab16;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

interface EventHandler {
    void handle(Event event);
    String getHandlerName();
}

@FunctionalInterface
interface ResultProcessor {
    String processResults(List<String> participants);
}
abstract class EventLogger {
    protected String loggerName;

    public EventLogger(String name) {
        this.loggerName = name;
    }

    public abstract void log(String message);

    public void showLoggerInfo() {
        System.out.println("Логгер: " + loggerName);
    }
}

class Event {
    private String type;
    private LocalDate date;
    private List<String> participants;
    private String status;

    public Event(String type, LocalDate date) {
        this.type = type;
        this.date = date;
        this.participants = new ArrayList<>();
        this.status = "Запланировано";
    }

    public void addParticipant(String name) {
        participants.add(name);
    }

    public void displayInfo() {
        System.out.println("Событие: " + type);
        System.out.println("Дата: " + date);
        System.out.println("Статус: " + status);
        System.out.println("Участники: " + participants);
    }

    public void changeStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Статус изменен на: " + newStatus);
    }

    // Метод, принимающий обработчик события
    public void processWithHandler(EventHandler handler) {
        System.out.println("\nОбработка события через: " + handler.getHandlerName());
        handler.handle(this);
    }

    // Метод, принимающий процессор результатов
    public void processResults(ResultProcessor processor) {
        System.out.println("\nОбработка результатов:");
        String result = processor.processResults(participants);
        System.out.println("Результат: " + result);
    }

    // Геттеры
    public String getType() { return type; }
    public LocalDate getDate() { return date; }
    public List<String> getParticipants() { return participants; }
    public String getStatus() { return status; }
}

class StandardLogger extends EventLogger {
    public StandardLogger(String name) {
        super(name);
    }

    @Override
    public void log(String message) {
        System.out.println("[STANDARD] " + message);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ АНОНИМНЫХ КЛАССОВ ===\n");

        // Создаем события
        Event sportsEvent = new Event("Спортивное соревнование", LocalDate.of(2024, 6, 15));
        sportsEvent.addParticipant("Анна");
        sportsEvent.addParticipant("Борис");
        sportsEvent.addParticipant("Виктор");

        Event concertEvent = new Event("Музыкальный концерт", LocalDate.of(2024, 7, 20));
        concertEvent.addParticipant("Группа 'Рокеры'");
        concertEvent.addParticipant("Зритель 1");
        concertEvent.addParticipant("Зритель 2");

        // 1. АНОНИМНЫЙ КЛАСС, РЕАЛИЗУЮЩИЙ ИНТЕРФЕЙС
        System.out.println("1. АНОНИМНЫЙ КЛАСС ДЛЯ ИНТЕРФЕЙСА EventHandler:");

        EventHandler emailHandler = new EventHandler() {
            private int emailsSent = 0;

            @Override
            public void handle(Event event) {
                emailsSent++;
                System.out.println("Отправка email о событии: " + event.getType());
                System.out.println("Дата события: " + event.getDate());
                System.out.println("Всего отправлено писем: " + emailsSent);
            }

            @Override
            public String getHandlerName() {
                return "Email-обработчик";
            }

            // ДОПОЛНИТЕЛЬНЫЙ МЕТОД - доступен только внутри анонимного класса
            public void resetCounter() {
                emailsSent = 0;
                System.out.println("Счетчик сброшен");
            }
        };

        // Использование анонимного класса
        sportsEvent.processWithHandler(emailHandler);

        // 2. АНОНИМНЫЙ КЛАСС, НАСЛЕДУЮЩИЙ ОТ ОБЫЧНОГО КЛАССА
        System.out.println("\n2. АНОНИМНЫЙ КЛАСС, НАСЛЕДУЮЩИЙ ОТ КЛАССА:");

        StandardLogger fileLogger = new StandardLogger("Файловый логгер") {
            private int logCount = 0;

            @Override
            public void log(String message) {
                logCount++;
                super.log("Запись #" + logCount + ": " + message);
                System.out.println("   Сохранено в файл: event_log.txt");
            }

            // ПЕРЕОПРЕДЕЛЕНИЕ неабстрактного метода
            @Override
            public void showLoggerInfo() {
                System.out.println("=== Информация об анонимном логгере ===");
                System.out.println("Имя: " + loggerName);
                System.out.println("Записей сделано: " + logCount);
            }

            // ДОБАВЛЕНИЕ нового метода
            public void showStats() {
                System.out.println("Статистика: " + logCount + " записей");
            }
        };

        // Использование анонимного класса-наследника
        fileLogger.log("Создано спортивное событие");
        fileLogger.showLoggerInfo();

        // 3. АНОНИМНЫЙ КЛАСС, НАСЛЕДУЮЩИЙ ОТ АБСТРАКТНОГО КЛАССА
        System.out.println("\n3. АНОНИМНЫЙ КЛАСС ДЛЯ АБСТРАКТНОГО КЛАССА:");

        EventLogger consoleLogger = new EventLogger("Консольный логгер") {
            private String prefix = "[CONSOLE] ";

            @Override
            public void log(String message) {
                System.out.println(prefix + LocalDate.now() + " - " + message);
            }
        };

        consoleLogger.log("Событие зарегистрировано в системе");
        consoleLogger.showLoggerInfo();

        // 4. ПЕРЕДАЧА АНОНИМНОГО КЛАССА В МЕТОД
        System.out.println("\n4. ПЕРЕДАЧА АНОНИМНОГО ОБЪЕКТА В МЕТОД:");

        // Создание и передача анонимного класса напрямую
        sportsEvent.processWithHandler(new EventHandler() {
            @Override
            public void handle(Event event) {
                System.out.println("Экспресс-обработка события: " + event.getType());
                event.changeStatus("В обработке");
            }

            @Override
            public String getHandlerName() {
                return "Экспресс-обработчик";
            }
        });

        // 5. НЕСКОЛЬКО АНОНИМНЫХ КЛАССОВ ДЛЯ ОДНОГО ИНТЕРФЕЙСА
        System.out.println("\n5. РАЗНЫЕ АНОНИМНЫЕ РЕАЛИЗАЦИИ ОДНОГО ИНТЕРФЕЙСА:");

        EventHandler[] handlers = {
                // Первый обработчик
                new EventHandler() {
                    @Override
                    public void handle(Event event) {
                        System.out.println("СМС уведомление о событии: " + event.getType());
                    }

                    @Override
                    public String getHandlerName() {
                        return "SMS-уведомления";
                    }
                },

                // Второй обработчик
                new EventHandler() {
                    @Override
                    public void handle(Event event) {
                        System.out.println("Push-уведомление для события: " + event.getType());
                        System.out.println("Дата: " + event.getDate());
                    }

                    @Override
                    public String getHandlerName() {
                        return "Push-уведомления";
                    }
                },

                // Третий обработчик
                new EventHandler() {
                    @Override
                    public void handle(Event event) {
                        System.out.println("Сообщение в Telegram: " + event.getType());
                        if (event.getParticipants().size() > 2) {
                            System.out.println("Много участников!");
                        }
                    }

                    @Override
                    public String getHandlerName() {
                        return "Telegram-бот";
                    }
                }
        };

        // Использование всех обработчиков
        for (EventHandler handler : handlers) {
            concertEvent.processWithHandler(handler);
        }

        // 6. ЗАМЕНА АНОНИМНОГО КЛАССА ЛЯМБДА-ВЫРАЖЕНИЕМ
        System.out.println("\n6. ЗАМЕНА АНОНИМНОГО КЛАССА ЛЯМБДА-ВЫРАЖЕНИЕМ:");

        // Старый способ с анонимным классом
        ResultProcessor oldProcessor = new ResultProcessor() {
            @Override
            public String processResults(List<String> participants) {
                return "Участников: " + participants.size() + ", первый: " +
                        (participants.isEmpty() ? "нет" : participants.get(0));
            }
        };

        // Новый способ с лямбда-выражением (только для функциональных интерфейсов!)
        ResultProcessor lambdaProcessor = participants -> {
            if (participants.isEmpty()) {
                return "Нет участников";
            }
            return "Победитель: " + participants.get(0) +
                    " (всего: " + participants.size() + ")";
        };

        // Использование обоих вариантов
        System.out.println("Анонимный класс:");
        sportsEvent.processResults(oldProcessor);

        System.out.println("\nЛямбда-выражение:");
        sportsEvent.processResults(lambdaProcessor);

        // 7. ИСПОЛЬЗОВАНИЕ ВСТРОЕННЫХ ФУНКЦИОНАЛЬНЫХ ИНТЕРФЕЙСОВ
        System.out.println("\n7. ВСТРОЕННЫЕ ФУНКЦИОНАЛЬНЫЕ ИНТЕРФЕЙСЫ:");

        // Consumer - принимает параметр, ничего не возвращает
        Consumer<Event> eventConsumer = new Consumer<Event>() {
            @Override
            public void accept(Event event) {
                System.out.println("Потребление события: " + event.getType());
                event.displayInfo();
            }
        };

        // Использование Consumer
        eventConsumer.accept(sportsEvent);

        // Лямбда для Consumer
        Consumer<Event> lambdaConsumer = event ->
                System.out.println("Лямбда: Краткая информация о " + event.getType());

        lambdaConsumer.accept(concertEvent);

        // 8. ДОСТУП К ЛОКАЛЬНЫМ ПЕРЕМЕННЫМ
        System.out.println("\n8. ДОСТУП К ЛОКАЛЬНЫМ ПЕРЕМЕННЫМ:");

        final String city = "Москва"; // Должна быть final или effectively final
        int year = 2024; // effectively final

        EventHandler localHandler = new EventHandler() {
            @Override
            public void handle(Event event) {
                System.out.println("Событие в городе: " + city);
                System.out.println("Год проведения: " + year);
                // year++; // ОШИБКА - переменная должна быть effectively final
            }

            @Override
            public String getHandlerName() {
                return "Локальный обработчик для " + city;
            }
        };

        sportsEvent.processWithHandler(localHandler);

        // 9. СРАВНЕНИЕ С ОБЫЧНОЙ РЕАЛИЗАЦИЕЙ
        System.out.println("\n9. СРАВНЕНИЕ С ОБЫЧНОЙ РЕАЛИЗАЦИЕЙ:");

        // Обычная реализация (отдельный класс)
        class DatabaseHandler implements EventHandler {
            @Override
            public void handle(Event event) {
                System.out.println("Сохранение в БД: " + event.getType());
            }

            @Override
            public String getHandlerName() {
                return "DatabaseHandler";
            }
        }

        DatabaseHandler dbHandler = new DatabaseHandler();
        EventHandler anonymousHandler = new EventHandler() {
            @Override
            public void handle(Event event) {
                System.out.println("Анонимное сохранение: " + event.getType());
            }

            @Override
            public String getHandlerName() {
                return "Анонимный обработчик БД";
            }
        };

        System.out.println("Обычный класс:");
        concertEvent.processWithHandler(dbHandler);

        System.out.println("\nАнонимный класс:");
        concertEvent.processWithHandler(anonymousHandler);

        // 10. ПРЕИМУЩЕСТВА И НЕДОСТАТКИ
        System.out.println("\n=== ИТОГИ ===");
        System.out.println("\nПРЕИМУЩЕСТВА АНОНИМНЫХ КЛАССОВ:");
        System.out.println("• Компактный синтаксис для одноразовых реализаций");
        System.out.println("• Не нужно создавать отдельные файлы классов");
        System.out.println("• Прямой доступ к локальным переменным");
        System.out.println("• Можно добавлять дополнительные методы и поля");

        System.out.println("\nНЕДОСТАТКИ/ОГРАНИЧЕНИЯ:");
        System.out.println("• Нельзя использовать повторно");
        System.out.println("• Усложняют чтение кода при большой реализации");
        System.out.println("• Нельзя иметь конструкторы");
        System.out.println("• Для функциональных интерфейсов лучше использовать лямбды");

        System.out.println("\nКОГДА ИСПОЛЬЗОВАТЬ:");
        System.out.println("• Одноразовая реализация интерфейса/класса");
        System.out.println("• Нужны дополнительные поля/методы (лямбды не поддерживают)");
        System.out.println("• Переопределение нескольких методов");
        System.out.println("• Тестовый или временный код");
    }
}