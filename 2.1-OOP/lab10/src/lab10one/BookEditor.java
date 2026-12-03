package lab10one;

public interface BookEditor {
    void generateBook(String title, int numberPages);
    void swapPages(int firstPageNumber, int secondPageNumber);
    void updatePage(int pageNumber, String content);
    void removePage(int pageNumber);
}
