package lab10one;

import java.util.Map;
import java.util.TreeMap;

public class Book implements BookEditor {

    private String title;
    private Map<Integer, Page> pages;

    public Book(String title, int numberPages) {
        generateBook(title, numberPages);
    }

    @Override
    public void generateBook(String title, int numberPages) {
        if (numberPages <= 0) {
            throw new InvalidPageException("The number of the book must be positive");
        }

        this.title = title;
        this.pages = new TreeMap<>();

        for (int number = 1; number <= numberPages; number++) {
            pages.put(number, new Page(number, ""));
        }

    }

    public void addPage(Page page) {
        if (page == null) {
            throw new InvalidPageException("The page cant be null");
        }

        int number = page.getNumber();

        if (pages.containsKey(number)) {
            throw new InvalidPageException("The page alreadt exists");
        }

        pages.put(number, new Page(number, page.getContent()));
    }

    @Override
    public void swapPages(int firstPageNumber, int secondPageNumber) {

        Page first = pages.get(firstPageNumber);
        Page second = pages.get(secondPageNumber);

        if (first == null || second == null) {
            throw new InvalidPageException("Invalid page");
        }

        String tempContent = first.getContent();
        first.setContent(second.getContent());
        second.setContent(tempContent);
    }

    @Override
    public void updatePage(int pageNumber, String content) {

        if (!pages.containsKey(pageNumber)) {
            throw new InvalidPageException("The page you are trying to update does not exists");
        }

        pages.put(pageNumber, new Page(pageNumber, content));
    }

    @Override
    public void removePage(int pageNumber) {

        Page removed = pages.remove(pageNumber);

        if (removed == null) {
            throw new InvalidPageException("There is no page number with the given one");
        }

    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        result.append("Книга: ")
                .append(title)
                .append("\nБрой страници: ")
                .append(pages.size())
                .append("\n");

        pages.forEach((pageNumber, page) -> {
            result.append(page).append("\n");
        });

        return result.toString();
    }

    public void printPageReport() {
        for (Map.Entry<Integer, Page> entry : pages.entrySet()) {
            int key = entry.getKey();
            Page page = entry.getValue();

            boolean matches = key == page.getNumber();

            if (!matches) {
                throw  new InvalidPageException("the key and the page number does not match");e
            }

            System.out.println(key + " " + page.getNumber() + " " +  page.getContent().length());
        }

    }
}
