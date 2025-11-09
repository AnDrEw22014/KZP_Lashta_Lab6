package KI_305_Lashta_Lab6;

/**
 * Клас Main демонструє роботу параметризованого класу Dictionary.
 */
public class Main {
    public static void main(String[] args) {
        // Створення словника для пар "Word" → "Translation"
        Dictionary<Word, Translation> dict = new Dictionary<>();

        // Додавання елементів
        dict.put(new Word("apple"), new Translation("яблуко"));
        dict.put(new Word("banana"), new Translation("банан"));
        dict.put(new Word("cherry"), new Translation("вишня"));

        System.out.println("=== Вміст словника ===");
        dict.displayAll();

        // Пошук максимального ключа
        Word maxKey = dict.findMaxKey();
        System.out.println("\nМаксимальний ключ: " + maxKey);

        // Отримання перекладу
        System.out.println("\nОтримати переклад слова 'banana': " +
                dict.get(new Word("banana")));

        // Видалення елемента
        dict.remove(new Word("banana"));
        System.out.println("\nПісля видалення 'banana':");
        dict.displayAll();
    }
}
