package lab25;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Клиент запущен");
        System.out.println("Введите данные события в формате: название:участники:бюджет");
        System.out.println("Пример: Концерт:100:30000");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        scanner.close();

        try (Socket socket = new Socket("localhost", 12345)) {
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            System.out.println("Подключение к серверу...");

            // Отправляем данные на сервер
            out.println(input);
            System.out.println("Отправлено на сервер: " + input);

            // Получаем ответ от сервера
            String response = in.readLine();
            System.out.println("Ответ сервера: " + response);

        } catch (IOException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
        }
    }
}