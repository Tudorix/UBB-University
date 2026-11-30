package Utils.Paging;

import java.util.List;

public class Page<T> {
    private final List<T> elementsOnPage;
    private final int totalNumberOfElements;

    public Page(List<T> elementsOnPage, int totalNumberOfElements) {
        this.elementsOnPage = elementsOnPage;
        this.totalNumberOfElements = totalNumberOfElements;
    }

    public List<T> getElementsOnPage() {
        return elementsOnPage;
    }

    public int getTotalNumberOfElements() {
        return totalNumberOfElements;
    }
}
