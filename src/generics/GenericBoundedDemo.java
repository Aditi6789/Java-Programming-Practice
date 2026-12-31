public class GenericBoundedDemo {
    static class Calculator<T extends Number> {
        private T num1;
        private T num2;

        public Calculator(T num1, T num2) {
            this.num1 = num1;
            this.num2 = num2;
        }

        public double add() {
            return num1.doubleValue() + num2.doubleValue();
        }

        public double multiply() {
            return num1.doubleValue() * num2.doubleValue();
        }

        public void display() {
            System.out.println("Num1: " + num1 + ", Num2: " + num2);
            System.out.println("Sum: " + add());
            System.out.println("Product: " + multiply());
        }
    }

    public static <T extends Comparable<T>> T findMax(T a, T b) {
        if (a.compareTo(b) > 0) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        Calculator<Integer> intCalc = new Calculator<>(10, 20);
        intCalc.display();

        Calculator<Double> doubleCalc = new Calculator<>(5.5, 2.5);
        doubleCalc.display();

        System.out.println("Max Integer: " + findMax(15, 25));
        System.out.println("Max String: " + findMax("Aditi", "Jain"));
        System.out.println("Max Double: " + findMax(3.14, 2.71));
    }
}
