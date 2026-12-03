class Animal {
    // Original method in the superclass
    public void sound() {
        System.out.println("Animal makes a sound");
    }

    // Overloaded method: different parameter
    public void sound(String type) {
        System.out.println("Animal sound: " + type);
    }
}

class Dog extends Animal {
    // Overriding the superclass method
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodOverloadingOverridingDemo {
    public static void main(String[] args) {
        Animal animal = new Animal();

        // Overloading: method selected by arguments
        animal.sound();
        animal.sound("Growling");

        // Overriding: method selected by actual object
        Animal myDog = new Dog();
        myDog.sound();
    }
}
