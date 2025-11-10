// Program to Demonstrate All Types of Inheritance in Java
// Example: Animal Kingdom 🐾

// 1️⃣ SINGLE INHERITANCE
// Parent → Child → Animal → Mammal
class Animal {
    void eat() {
        System.out.println("Animals eat food to survive.");
    }
}

class Mammal extends Animal {
    void breathe() {
        System.out.println("Mammals breathe through lungs.");
    }
}


// 2️⃣ MULTILEVEL INHERITANCE
// Animal → Mammal → Dog
class Dog extends Mammal {
    void bark() {
        System.out.println("Dog barks loudly!");
    }
}


// 3️⃣ HIERARCHICAL INHERITANCE
// Animal → Bird
// Animal → Fish
class Bird extends Animal {
    void fly() {
        System.out.println("Birds can fly high in the sky.");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("Fish swim gracefully in water.");
    }
}


// 4️⃣ MULTIPLE INHERITANCE (Using Interfaces)
// Java supports multiple inheritance through interfaces only.
interface Pet {
    void showAffection();
}

interface Trained {
    void followCommands();
}

// Hybrid Example: PetDog extends Dog (class) and implements Pet & Trained (interfaces)
class PetDog extends Dog implements Pet, Trained {

    @Override
    public void showAffection() {
        System.out.println("PetDog wags its tail to show affection.");
    }

    @Override
    public void followCommands() {
        System.out.println("PetDog follows commands like 'sit' and 'stay'.");
    }
}


// MAIN CLASS to Test All Inheritance Types
public class Animal_main {
    public static void main(String[] args) {

        System.out.println("=== Single Inheritance ===");
        Mammal mammal = new Mammal();
        mammal.eat();
        mammal.breathe();

        System.out.println("\n=== Multilevel Inheritance ===");
        Dog dog = new Dog();
        dog.eat();
        dog.breathe();
        dog.bark();

        System.out.println("\n=== Hierarchical Inheritance ===");
        Bird bird = new Bird();
        bird.eat();
        bird.fly();

        Fish fish = new Fish();
        fish.eat();
        fish.swim();

        System.out.println("\n=== Multiple Inheritance (Using Interfaces) ===");
        PetDog petDog = new PetDog();
        petDog.eat();
        petDog.bark();
        petDog.showAffection();
        petDog.followCommands();
    }
}
