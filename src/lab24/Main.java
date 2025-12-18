package lab24;
import java.io.*;


class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int age;

    // Конструктор
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Конструктор Person вызван!");
    }

    // Метод для вывода информации
    public void printInfo() {
        System.out.println("Имя: " + name + ", Возраст: " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        // Путь к файлу, созданному в предыдущей лабораторной
        String filename = "person.dat";

        try {
            // 1. Создаем потоки для чтения
            FileInputStream fileIn = new FileInputStream(filename);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);

            System.out.println("Начинаем десериализацию...");

            // 2. Десериализуем объект
            Person restoredPerson = (Person) objectIn.readObject();

            System.out.println("Десериализация завершена!");

            // 3. Выводим восстановленные данные
            System.out.println("\nВосстановленные данные:");
            restoredPerson.printInfo();

            // 4. Анализ результата
            System.out.println("\nАнализ:");
            System.out.println("1. Объект успешно восстановлен из файла.");
            System.out.println("2. Конструктор НЕ был вызван при десериализации.");
            System.out.println("3. Java восстановила состояние объекта напрямую из потока байтов.");
            System.out.println("4. Данные должны совпадать с исходными.");

            // 5. Закрываем потоки
            objectIn.close();
            fileIn.close();

            System.out.println("\nПотоки закрыты. Работа завершена.");

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filename);
            System.out.println("Сначала создайте файл с помощью сериализации.");
        } catch (IOException e) {
            System.out.println("Ошибка ввода/вывода: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Класс не найден: " + e.getMessage());
        }
    }
}
