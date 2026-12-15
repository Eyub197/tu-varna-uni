package lab10one;

public class Page implements Comparable<Page> {
    private int number;
    private String content;

    public Page(int number, String content) {
        setNumber(number);
        setContent(content);
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number <= 0) {
            throw new InvalidPageException("Number must be positive");
        }

        this.number = number;

    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if (content == null || content.isEmpty()) {
            throw new InvalidPageException("Content must not be empty");
        }

        this.content = content;
    }

    @Override
    public int compareTo(Page other) {
        return Integer.compare(this.number, other.number);
    }

    @Override
    public String toString() {
        return "Page{" +
                "number=" + number +
                ", content='" + content + '\'' +
                '}';
    }
}
