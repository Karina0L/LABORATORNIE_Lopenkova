package lab8;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
class A {
    private String T;
    private LocalDate D;
    private List<String> R = new ArrayList<>();
    private String S;
    public A(String type, LocalDate date) {
        setType(type);
        this.D = date;
        this.S = "Новое";
    }
    public String getType() { return T; }
    public LocalDate getDate() { return D; }
    public String getStatus() { return S; }
    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            System.out.println("Ошибка: тип не может быть пустым");
            return;
        }
        this.T = type;
    }

    public void setDate(LocalDate date) {
        if (date != null) {
            this.D = date;
        }
    }
    public void setStatus(String status) {
        this.S = status;
    }
    public void р(String name) {
        if (name != null && !name.trim().isEmpty()) {
            R.add(name);
        }
    }
    // Обработать событие
    public void process() {
        System.out.println("Обрабатывается событие: " + T);
        S = "Обработано";
    }
    // Показать информацию
    public void showInfo() {
        System.out.println("=== " + T + " ===");
        System.out.println("Дата: " + D);
        System.out.println("Участники: " + R);
        System.out.println("Статус: " + S);
    }
}
class B extends A {
    private String a;
    public B(String type, LocalDate date, String agenda) {
        super(type, date);
        this.a = agenda;
    }
    public String getAgenda() { return a; }
    @Override
    public void process() {
        System.out.println("Проводим деловое событие: " + getType());
        System.out.println("Повестка: " + a);
        setStatus("Проведено");
    }
    public void makeDecision() {
        System.out.println("Принимаем решение по: " + a);
    }
}





// наследуемы класс от EVENT
class C extends A {
    private String location;  // Место проведения
    public C(String type, LocalDate date, String location) {
        super(type, date);
        this.location = location;
    }
    public String getLocation() { return location; }
    // переопределение метода
    @Override
    public void process() {
        System.out.println("Проводим развлекательное событие в " + location);
        setStatus("Завершено");
    }
    // Свой метод
    public void haveFun() {
        System.out.println("Веселимся в " + location + "!");
    }
}





// Главный класс
public class lab8 {
    public static void main(String[] args) {
        System.out.println("=== СОЗДАЕМ СОБЫТИЯ ===");
        // Создаем разные события
        B meeting = new B("Совещание",
        LocalDate.of(1969, 12, 10), "План на год");
        meeting.р("Иван");
        meeting.р("Мария");
        C party = new C("Вечеринка",
        LocalDate.of(2024, 12, 15), "Клуб 'Звезда'");
        party.р("Анна");
        party.р("Петр");
        party.р("Ольга");
        // Показываем информацию
        meeting.showInfo();
        party.showInfo();
        System.out.println("\n=== ОБРАБАТЫВАЕМ СОБЫТИЯ ===");
        // Обрабатываем события - каждый по-своему!
        meeting.process();
        party.process();
        System.out.println("\n=== СПЕЦИАЛЬНЫЕ МЕТОДЫ ===");
        // У каждого типа свои особенные методы
        meeting.makeDecision();
        party.haveFun();
        System.out.println("\n=== ПОСЛЕ ОБРАБОТКИ ===");
        // Снова показываем информацию
        meeting.showInfo();
        party.showInfo();

    }
}