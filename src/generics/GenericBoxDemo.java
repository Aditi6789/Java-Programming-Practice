package generics;

// Generic Class - Kisi bhi type ke saath kaam karegi
class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }
    public T get() {
        return value;
    }
}

public class GenericBoxDemo {
    public static void main(String[] args) {
        Box<String> nameBox = new Box<>();
        nameBox.set("Aditi");
        System.out.println("Name: " + nameBox.get());

        Box<Integer> ageBox = new Box<>();
        ageBox.set(21);
        System.out.println("Age: " + ageBox.get());

        // Generic Method
        printData("Hello Java");
        printData(100);
    }

    public static <T> void printData(T data) {
        System.out.println("Data: " + data);
    }
}
