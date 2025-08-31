interface Box<T> {
    void add(T item);

    T get();
}

class StringBox implements Box<String> {
    private String content;

    @Override
    public void add(String item) {
        this.content = item;
    }

    @Override
    public String get() {
        return content;
    }
}

class IntegerBox implements Box<Integer> {
    private Integer content;

    @Override
    public void add(Integer item) {
        this.content = item;
    }

    @Override
    public Integer get() {
        return content;
    }
}

public class generic_instatnce {
    public static void main(String[] args) {
        Box<String> stringBox = new StringBox();
        stringBox.add("Hello, Generics!");
        String content = stringBox.get();
        System.out.println(content); // Output: "Hello, Generics!"

        Box<Integer> intBox = new IntegerBox();
        intBox.add(42);
        int intValue = intBox.get();
        System.out.println(intValue); // Output: 42
    }
}
