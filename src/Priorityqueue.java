import java.util.ArrayList;
import java.util.List;

void main() {

    PriorityQueue<Task> queue = new PriorityQueue<>();

    queue.enqueue(new Task("Huiswerk", 2));
    queue.enqueue(new Task("Game spelen", 5));
    queue.enqueue(new Task("Project inleveren", 1));

    System.out.println("Volgorde:");

    while (!queue.isEmpty()) {
        System.out.println(queue.dequeue());
    }
}

class Task {

    public String name;
    public int priority;

    public Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return name + " (priority " + priority + ")";
    }
}

class PriorityQueue<T extends Task> {

    private List<T> items = new ArrayList<>();

    public void enqueue(T item) {

        int index = 0;

        while (
                index < items.size()
                        && items.get(index).priority <= item.priority) {

            index++;
        }

        items.add(index, item);
    }

    public T dequeue() {

        if (items.isEmpty()) {
            return null;
        }

        return items.remove(0);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
