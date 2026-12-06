import java.util.LinkedList;

void main() {

    HashTable table = new HashTable();

    table.put("Dog", "Bark");
    table.put("Cat", "Meow");
    table.put("Bird", "Tweet");

    System.out.println(table.get("Dog"));
    System.out.println(table.get("Cat"));
    System.out.println(table.get("Bird"));
}

class HashTable {

    private LinkedList<Entry>[] buckets;

    public HashTable() {

        buckets = new LinkedList[10];

        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    public void put(String key, String value) {

        int index = hash(key);

        for (Entry entry : buckets[index]) {

            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        buckets[index].add(new Entry(key, value));
    }

    public String get(String key) {

        int index = hash(key);

        for (Entry entry : buckets[index]) {

            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    private int hash(String key) {

        int hashCode = Math.abs(key.hashCode());

        return hashCode % buckets.length;
    }
}

class Entry {

    String key;
    String value;

    public Entry(String key, String value) {
        this.key = key;
        this.value = value;
    }
}
