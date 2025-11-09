package KI_305_Lashta_Lab6;

/**
 * Клас Word представляє слово з мови оригіналу.
 */
public class Word implements Comparable<Word> {
    private final String text;

    public Word(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public int compareTo(Word o) {
        return text.compareToIgnoreCase(o.text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Word)) return false;
        Word word = (Word) o;
        return text.equalsIgnoreCase(word.text);
    }

    @Override
    public int hashCode() {
        return text.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return text;
    }
}
