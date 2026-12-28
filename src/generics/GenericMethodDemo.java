package generics;

public class GenericMethodDemo {
    public static <T> void printArray(T[] arr) {
        for (T x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Integer[] a = {1, 2, 3};
        String[] b = {"Aditi", "Java"};
        printArray(a);
        printArray(b);
    }
}
