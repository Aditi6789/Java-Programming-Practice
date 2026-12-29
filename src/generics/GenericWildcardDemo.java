import java.util.ArrayList;
import java.util.List;

public class GenericWildcardDemo {
    public static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.println(n);
        }
    }

    public static void addIntegers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
    }

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);

        List<Double> doubleList = new ArrayList<>();
        doubleList.add(1.5);
        doubleList.add(2.5);

        System.out.println("Integer List:");
        printNumbers(intList);

        System.out.println("Double List:");
        printNumbers(doubleList);

        List<Number> numList = new ArrayList<>();
        addIntegers(numList);
        System.out.println("After adding Integers to Number List:");
        printNumbers(numList);

        List<Object> objList = new ArrayList<>();
        addIntegers(objList);
        System.out.println("Object List: " + objList);
    }
}
