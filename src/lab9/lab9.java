package lab9;

import java.util.ArrayList;
import java.util.List;

public class lab9 {
    public static void main(String[] args) {
        // 1. Создаем ArrayList и добавляем не менее 5 объектов
        List<Hero> heroes = new ArrayList<>();
        heroes.add(new Hero("Артур", 100));
        heroes.add(new Hero("Гвен", 14));
        heroes.add(new Hero("Ланселот", 75));
        heroes.add(new Hero("Мерлин", 50));
        heroes.add(new Hero("Моргана", 14));

        // 2. Выводим весь список в консоль (for и for-each)
        System.out.println("=== Вывод через for ===");
        for (int i = 0; i < heroes.size(); i++) {
            System.out.println(heroes.get(i));
        }

        System.out.println("\n=== Вывод через for-each ===");
        heroes.forEach(hero -> System.out.println(hero));

        // 3. Добавляем объект в начало и в конец
        heroes.add(0, new Hero("Персеваль", 60)); // в начало
        heroes.add(new Hero("Тристан", 45)); // в конец

        System.out.println("\n=== После добавления в начало и конец ===");
        heroes.forEach(System.out::println);

        // 4. Удаляем элемент по индексу и по значению
        heroes.remove(2); // удаляем по индексу 2
        Hero heroToRemove = heroes.get(3); // получаем объект для удаления
        heroes.remove(heroToRemove); // удаляем по значению

        System.out.println("\n=== После удалений ===");
        heroes.forEach(System.out::println);

        // 5. Выводим текущий размер списка
        System.out.println("\nРазмер списка: " + heroes.size());

        // 6. Получаем элемент по индексу и выводим одно из полей
        Hero selectedHero = heroes.get(1);
        System.out.println("\nИмя героя с индексом 1: " + selectedHero.getName());

        // 7. Изменяем одно поле у выбранного объекта через set()
        selectedHero.setEnergy(95);
        System.out.println("После изменения энергии: " + selectedHero);

        // 8. Находим первый объект с энергией < 20
        System.out.println("\n=== Поиск героя с энергией < 20 ===");
        for (Hero hero : heroes) {
            if (hero.getEnergy() < 20) {
                System.out.println("Найден герой: " + hero);
                break;
            }
        }

        // 9. Проверяем, содержится ли в списке конкретный объект
        Hero testHero = new Hero("Гвен", 15);
        System.out.println("\nСодержится ли " + testHero + " в списке: " +
                heroes.contains(testHero));

        // Демонстрация с существующим объектом
        System.out.println("Содержится ли " + selectedHero + " в списке: " +
                heroes.contains(selectedHero));

        // 10. Очищаем список и выводим его размер
        heroes.clear();
        System.out.println("\nРазмер списка после очистки: " + heroes.size());
        System.out.println("Список пустой: " + heroes.isEmpty());
    }
}
