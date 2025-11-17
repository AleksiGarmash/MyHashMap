public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private Node<K, V>[] table;
    private int size;
    private int capacity;
    private final float loadFactor;
    private int threshold;

    // Внутренний класс для узлов
    private static class Node<K, V> {
        final K key;
        V value;
        Node<K, V> next;
        final int hash;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    // Конструкторы
    public MyHashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public MyHashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public MyHashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        }
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal load factor: " + loadFactor);
        }

        this.capacity = initialCapacity;
        this.loadFactor = loadFactor;
        this.table = new Node[capacity];
        this.threshold = (int)(capacity * loadFactor);
    }

    // Основные методы
    public V put(K key, V value) {
        // Проверяем необходимость расширения
        if (size >= threshold) {
            resize();
        }

        int hash = hash(key);
        int index = getIndex(hash);

        // Проверяем, существует ли уже ключ
        Node<K, V> currentNode = table[index];
        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {
                // Обновляем существующее значение
                V oldValue = currentNode.value;
                currentNode.value = value;
                return oldValue;
            }
            currentNode = currentNode.next;
        }

        // Добавляем новый узел в начало цепочки
        Node<K, V> newNode = new Node<>(hash, key, value, table[index]);
        table[index] = newNode;
        size++;

        return null;
    }

    public V get(K key) {
        int hash = hash(key);
        int index = getIndex(hash);

        Node<K, V> currentNode = table[index];
        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {
                return currentNode.value;
            }
            currentNode = currentNode.next;
        }

        return null;
    }

    public V remove(K key) {
        int hash = hash(key);
        int index = getIndex(hash);

        Node<K, V> currentNode = table[index];
        Node<K, V> prevNode = null;

        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {

                if (prevNode == null) {
                    // Удаляем первый узел в цепочке
                    table[index] = currentNode.next;
                } else {
                    // Удаляем узел из середины или конца
                    prevNode.next = currentNode.next;
                }

                size--;
                return currentNode.value;
            }

            prevNode = currentNode;
            currentNode = currentNode.next;
        }

        return null;
    }

    // Динамическое расширение таблицы
    private void resize() {
        int newCapacity = capacity * 2;
        if (newCapacity > Integer.MAX_VALUE) {
            newCapacity = Integer.MAX_VALUE;
        }

        Node<K, V>[] newTable = new Node[newCapacity];

        // Перехеширование всех элементов
        for (int i = 0; i < capacity; i++) {
            Node<K, V> currentNode = table[i];
            while (currentNode != null) {
                Node<K, V> nextNode = currentNode.next;
                int newIndex = getIndex(currentNode.hash, newCapacity);

                // Вставляем узел в новую таблицу (в начало цепочки)
                currentNode.next = newTable[newIndex];
                newTable[newIndex] = currentNode;

                currentNode = nextNode;
            }
        }

        table = newTable;
        capacity = newCapacity;
        threshold = (int)(capacity * loadFactor);

        System.out.println("Таблица расширена до размера: " + capacity);
    }

    // Вспомогательные методы
    private int hash(K key) {
        if (key == null) {
            return 0;
        }
        int h = key.hashCode();
        return h ^ (h >>> 16); // Улучшаем распределение
    }

    private int getIndex(int hash) {
        return getIndex(hash, capacity);
    }

    private int getIndex(int hash, int tableCapacity) {
        return (tableCapacity - 1) & hash; // Битовая маска для индекса
    }

    // Дополнительные методы
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        for (int i = 0; i < capacity; i++) {
            table[i] = null;
        }
        size = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "{}";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;

        for (int i = 0; i < capacity; i++) {
            Node<K, V> currentNode = table[i];
            while (currentNode != null) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(currentNode.key).append("=").append(currentNode.value);
                first = false;
                currentNode = currentNode.next;
            }
        }

        sb.append("}");
        return sb.toString();
    }
}