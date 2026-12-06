import java.util.ArrayList;
import java.util.List;

void main() {

    Vet vet = new Vet();

    Dog dog = new Dog();
    Cat cat = new Cat();

    System.out.println("=== STARTWAARDEN ===");
    System.out.println("Dog health: " + dog.health);
    System.out.println("Cat health: " + cat.health);

    // Generic methode testen
    vet.healAnimal(dog, 20);
    vet.healAnimal(cat, 50);

    System.out.println("\n=== NA BEHANDELING ===");
    System.out.println("Dog health: " + dog.health);
    System.out.println("Cat health: " + cat.health);

    // Generic repository testen
    Repository<Dog> dogRepository = new Repository<>();
    Repository<Cat> catRepository = new Repository<>();

    dogRepository.add(dog);
    dogRepository.add(new Dog());

    catRepository.add(cat);
    catRepository.add(new Cat());

    System.out.println("\n=== REPOSITORY TEST ===");
    System.out.println("Aantal honden: " + dogRepository.count());
    System.out.println("Aantal katten: " + catRepository.count());

    // Generic repository algoritmes
    Dog strongestDog = dogRepository.findStrongest();
    Cat strongestCat = catRepository.findStrongest();

    System.out.println("\n=== STERKSTE DIER ===");
    System.out.println("Sterkste hond health: " + strongestDog.health);
    System.out.println("Sterkste kat health: " + strongestCat.health);

    // Simpele testset
    System.out.println("\n=== TESTRESULTATEN ===");

    System.out.println(
            dog.health == 120
                    ? "Test Dog Heal: GESLAAGD"
                    : "Test Dog Heal: GEFAALD");

    System.out.println(
            cat.health == 950
                    ? "Test Cat Heal: GESLAAGD"
                    : "Test Cat Heal: GEFAALD");

    System.out.println(
            dogRepository.count() == 2
                    ? "Test Dog Repository: GESLAAGD"
                    : "Test Dog Repository: GEFAALD");

    System.out.println(
            catRepository.count() == 2
                    ? "Test Cat Repository: GESLAAGD"
                    : "Test Cat Repository: GEFAALD");
}

class Animal {

    public int health;
    public int food;
    public int water;

    public void addHealth(int healthToAdd) {
        health += healthToAdd;
    }

    public void giveFood(int foodToAdd) {
        food += foodToAdd;
    }

    public void giveWater(int waterToAdd) {
        water += waterToAdd;
    }
}

class Dog extends Animal {

    public Dog() {
        health = 100;
        food = 100;
        water = 100;
    }
}

class Cat extends Animal {

    public Cat() {
        health = 900;
        food = 20;
        water = 50;
    }
}

class Vet {

    public <TAnimal extends Animal> TAnimal healAnimal(
            TAnimal animal,
            int healthToAdd) {

        animal.addHealth(healthToAdd);

        return animal;
    }

    public <TAnimal extends Animal> void feedAnimal(
            TAnimal animal,
            int foodToAdd) {

        animal.giveFood(foodToAdd);
    }
}

class Repository<TEntity extends Animal> {

    private final List<TEntity> entities = new ArrayList<>();

    public void add(TEntity entity) {
        entities.add(entity);
    }

    public TEntity get(int index) {
        return entities.get(index);
    }

    public List<TEntity> getAll() {
        return entities;
    }

    public int count() {
        return entities.size();
    }

    // Generic algoritme
    public TEntity findStrongest() {

        if (entities.isEmpty()) {
            return null;
        }

        TEntity strongest = entities.get(0);

        for (TEntity entity : entities) {

            if (entity.health > strongest.health) {
                strongest = entity;
            }
        }

        return strongest;
    }
}