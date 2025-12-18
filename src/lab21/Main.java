package lab21;

// Простое исключение для событий
class BadEventException extends Exception {
    BadEventException(String msg) {
        super(msg);
    }
}

// Простой класс события
class SimpleEvent {
    String name;
    int people;

    SimpleEvent(String name, int people) throws BadEventException {
        if (name == null || name.isEmpty()) {
            throw new BadEventException("Нет имени");
        }
        if (people <= 0) {
            throw new BadEventException("Людей должно быть больше 0");
        }
        this.name = name;
        this.people = people;
    }

    void show() {
        System.out.println(name + " - " + people + " человек");
    }
}

// Главный класс
public class Main {
    public static void main(String[] args) {
        System.out.println("Проверка событий:\n");

        // Пробуем создать события
        try {
            SimpleEvent e1 = new SimpleEvent("Концерт", 1000);
            e1.show();
        } catch (BadEventException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            SimpleEvent e2 = new SimpleEvent("", 50);
            e2.show();
        } catch (BadEventException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            SimpleEvent e3 = new SimpleEvent("Встреча", -5);
            e3.show();
        } catch (BadEventException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\nГотово!");
    }
}