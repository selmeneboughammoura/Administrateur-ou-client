package admoucli;

import java.util.Comparator;
public class SortByPrice implements Comparator<element> {
    public int compare(element a, element b) {
        return (int) Math.ceil(a.getPrixArticle() - b.getPrixArticle());
    }
}