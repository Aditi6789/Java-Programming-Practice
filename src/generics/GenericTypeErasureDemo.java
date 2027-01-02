import java.util.ArrayList;

public class GenericTypeErasureDemo {
    public static void main(String[] args) {
        ArrayList<String> strList = new ArrayList<>();
        ArrayList<Integer> intList = new ArrayList<>();
        System.out.println(strList.getClass() == intList.getClass());

        GenericBox<String> box = new GenericBox<>();
        System.out.println(box.getClass());
    }
}
