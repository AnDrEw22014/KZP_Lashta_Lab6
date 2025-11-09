package KI_305_Lashta_Lab6;

/**
 * Клас Translation представляє переклад певного слова.
 */
public class Translation {
    private final String translated;

    public Translation(String translated) {
        this.translated = translated;
    }

    public String getTranslated() {
        return translated;
    }

    @Override
    public String toString() {
        return translated;
    }
}
