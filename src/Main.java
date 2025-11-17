public class Main {

    public static void main(String[] args) {
        // Создаем небольшую HashMap для демонстрации расширения
        MyHashMap<String, Integer> map = new MyHashMap<>(4, 0.5f);

        System.out.println("Начальная capacity: " + map.getCapacity());

        // Добавляем элементы, чтобы вызвать расширение
        String[] fruits = {"apple", "banana", "cherry", "date", "elderberry", "fig", "grape"};

        for (int i = 0; i < fruits.length; i++) {
            map.put(fruits[i], i + 1);
            System.out.println("Добавлен: " + fruits[i] + " = " + (i + 1) +
                    ", size: " + map.size() + ", capacity: " + map.getCapacity());
        }

        // Тестируем основные операции
        System.out.println("\n=== Тестирование операций ===");
        System.out.println("get('banana'): " + map.get("banana"));
        System.out.println("containsKey('fig'): " + map.containsKey("fig"));
        System.out.println("remove('cherry'): " + map.remove("cherry"));
        System.out.println("После удаления: " + map);
        System.out.println("size: " + map.size());

        // Тестируем обновление значения
        System.out.println("\n=== Тестирование обновления ===");
        Integer oldValue = map.put("apple", 100);
        System.out.println("Обновление 'apple': старое значение = " + oldValue +
                ", новое значение = " + map.get("apple"));

        // Тестируем очистку
        System.out.println("\n=== Тестирование очистки ===");
        map.clear();
        System.out.println("После clear(): " + map);
        System.out.println("isEmpty: " + map.isEmpty());
    }
}
