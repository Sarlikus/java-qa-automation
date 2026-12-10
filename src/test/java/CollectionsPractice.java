import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsPractice {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>(); // создаем новый список
        cart.add("Клавиатура"); // добавляем значение
        cart.addFirst("Монитор"); // добавляем значение на первое место
        cart.addLast("Наушники"); // добаляем значение в конец
        System.out.println(cart.size()); // выводим на экран количество элементов в списке
        if (cart.contains("Клавиатура")) { // проверяем есть ли определенный элемент в списке
            System.out.println("Клавиатура уже есть в корзине");
        }
        cart.remove("Наушники"); // удаляем выбранный элемент
        for (String unit : cart) { // проходимся циклом for each тобы аспечатать все элементы массива
            System.out.println(unit);
        }

        Map<String, String> users = new HashMap<>(); //Создаем новый словарь (карта)
        users.put("admin", "qwerty123"); // добавляем пару ключ-значение
        users.put("tester", "pass2026"); // добавляем еще одну пару ключ-значение
        System.out.println(users.get("tester")); // достаем значение ключа
    }
}
