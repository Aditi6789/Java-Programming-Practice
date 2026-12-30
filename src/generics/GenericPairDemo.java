public class GenericPairDemo {
    static class Pair<K, V> {
        private K key;
        private V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public void setKey(K key) {
            this.key = key;
        }

        public void setValue(V value) {
            this.value = value;
        }

        public void display() {
            System.out.println("Key: " + key + ", Value: " + value);
        }
    }

    public static void main(String[] args) {
        Pair<String, Integer> student = new Pair<>("Aditi", 101);
        student.display();

        Pair<Integer, String> rollName = new Pair<>(101, "Aditi Jain");
        rollName.display();

        Pair<String, Double> price = new Pair<>("Laptop", 55000.50);
        price.display();

        System.out.println("Student Name: " + student.getKey());
        System.out.println("Student Roll: " + student.getValue());
    }
}
