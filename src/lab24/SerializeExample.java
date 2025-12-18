package lab24;

import java.io.*;

public class SerializeExample {
    public static void main(String[] args) {
        // Создаем объект
        Person person = new Person("Иван Иванов", 25);
        System.out.println("Исходный объект:");
        person.printInfo();

        // Сохраняем в файл
        String filename = "person.dat";

        try {
            FileOutputStream fileOut = new FileOutputStream(filename);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);

            objectOut.writeObject(person);

            objectOut.close();
            fileOut.close();

            System.out.println("\nОбъект сохранен в файл: " + filename);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
