package lab25;
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        System.out.println("Сервер запущен. Ожидание подключения...");

        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Клиент подключен");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            // Читаем запрос от клиента
            String request = in.readLine();
            System.out.println("Получено от клиента: " + request);

            // Обрабатываем запрос
            String response = processRequest(request);

            // Отправляем ответ
            out.println(response);
            System.out.println("Отправлен ответ: " + response);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static String processRequest(String request) {
        String[] parts = request.split(":");
        if (parts.length != 3) {
            return "Ошибка: Неверный формат. Используйте: название:участники:бюджет";
        }

        try {
            String name = parts[0];
            int participants = Integer.parseInt(parts[1]);
            int budget = Integer.parseInt(parts[2]);

            if (participants <= 0) {
                return "Ошибка: Количество участников должно быть больше 0";
            }

            int costPerPerson = budget / participants;

            if (costPerPerson < 500) {
                return "Событие '" + name + "' может быть организовано. " +
                        "Бюджет на человека: " + costPerPerson + " руб.";
            } else {
                return "Событие '" + name + "' слишком дорогое. " +
                        "Бюджет на человека: " + costPerPerson + " руб.";
            }

        } catch (NumberFormatException e) {
            return "Ошибка: Неверный формат чисел";
        }
    }
}
