import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

void main() {

    int amount = 100000;

    List<Integer> arrayList = new ArrayList<>();
    List<Integer> linkedList = new LinkedList<>();

    long start;
    long end;

    System.out.println("=== ARRAYLIST TEST ===");

    start = System.nanoTime();

    for (int i = 0; i < amount; i++) {
        arrayList.add(i);
    }

    end = System.nanoTime();

    System.out.println(
            "Toevoegen " + amount +
                    " items: " + (end - start) + " ns");



    System.out.println("\n=== LINKEDLIST TEST ===");

    start = System.nanoTime();

    for (int i = 0; i < amount; i++) {
        linkedList.add(i);
    }

    end = System.nanoTime();

    System.out.println(
            "Toevoegen " + amount +
                    " items: " + (end - start) + " ns");



    System.out.println("\n=== OPZOEK TEST ===");

    start = System.nanoTime();

    arrayList.get(amount - 1);

    end = System.nanoTime();

    System.out.println(
            "ArrayList get(last): " +
                    (end - start) + " ns");



    start = System.nanoTime();

    linkedList.get(amount - 1);

    end = System.nanoTime();

    System.out.println(
            "LinkedList get(last): " +
                    (end - start) + " ns");



    System.out.println("\n=== INSERT TEST ===");

    start = System.nanoTime();

    arrayList.add(amount / 2, 999);

    end = System.nanoTime();

    System.out.println(
            "ArrayList insert(middle): " +
                    (end - start) + " ns");



    start = System.nanoTime();

    linkedList.add(amount / 2, 999);

    end = System.nanoTime();

    System.out.println(
            "LinkedList insert(middle): " +
                    (end - start) + " ns");
}
