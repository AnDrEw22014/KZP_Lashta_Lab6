package KI_305_Lashta_Lab6;

import java.util.*;

/**
 * Параметризований клас Dictionary, що реалізує структуру даних "словник".
 * @param <K> тип ключа (має реалізовувати Comparable)
 * @param <V> тип значення
 */
public class Dictionary<K extends Comparable<K>, V> {
    private final TreeMap<K, V> data;

    /** Конструктор створює порожній словник */
    public Dictionary() {
        data = new TreeMap<>();
    }

    /** Додає елемент до словника */
    public void put(K key, V value) {
        data.put(key, value);
    }

    /** Видаляє елемент за ключем */
    public void remove(K key) {
        data.remove(key);
    }

    /** Отримує елемент за ключем */
    public V get(K key) {
        return data.get(key);
    }

    /** Повертає ключ з максимальним значенням (для непарного варіанту) */
    public K findMaxKey() {
        if (data.isEmpty()) return null;
        return data.lastKey();
    }

    /** Виводить усі пари ключ-значення */
    public void displayAll() {
        data.forEach((k, v) -> System.out.println(k + " → " + v));
    }
}
