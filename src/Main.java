import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Part 1.2: HashTable Testing ---");

        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(100);
        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(random.nextInt(1000000), "User" + i);
            table.put(key, "Value" + i);
        }

        table.printBucketSizes();

        System.out.println("\nTotal elements in table: 10000");

        System.out.println("\n--- Part 2.2: BST Testing ---");

        BST<Integer, String> tree = new BST<>();
        tree.put(50, "Root");
        tree.put(30, "Left Child");
        tree.put(70, "Right Child");
        tree.put(20, "Leaf 1");
        tree.put(40, "Leaf 2");
        tree.put(60, "Leaf 3");
        tree.put(80, "Leaf 4");

        System.out.println("Tree size: " + tree.size());

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        System.out.println("\n--- Testing Delete ---");
        System.out.println("Deleting key 30...");
        tree.delete(30);

        System.out.println("New size: " + tree.size());
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}