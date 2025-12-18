package lab22;

public class Main {
    public static void main(String[] args) {
        System.out.println("Демонстрация try-catch\n");

        // Пример 1: Деление на ноль
        try {
            int result = 10 / 0;
            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Поймали ошибку: " + e.getMessage());
        }

        // Пример 2: Массив
        int[] arr = {1, 2, 3};

        try {
            System.out.println("Элемент массива: " + arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Нет такого индекса в массиве!");
        }

        // Пример 3: Преобразование строки в число
        try {
            String text = "abc";
            int num = Integer.parseInt(text);
            System.out.println("Число: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Не могу превратить 'abc' в число!");
        }

        // Пример 4: Общий catch
        try {
            String s = null;
            System.out.println(s.length());
        } catch (Exception e) {
            System.out.println("Какая-то ошибка: " + e.getClass().getSimpleName());
        }

        System.out.println("\nПрограмма работает дальше!");
    }
}