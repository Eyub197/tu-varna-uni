package lab8;

public class Box<T> {
    private T value;

    public T setValue(T value) {
        return this.value;
    }

    public T getValue() {
        return value;
    }

    public boolean isEmpty(T value) {
        return  value == null;
    }
}
