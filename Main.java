// Overloading: same method name, different parameters
// Overriding: child class changes parent's method

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void sound() {
        System.out.println(name + " makes sound");
    }

    void sound(int times) {
        for (int i = 0; i < times; i++)
            System.out.println(name + " sound " + (i + 1));
    }

    void sound(String type) {
        System.out.println(name + " makes " + type + " sound");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " barks!");
    }

    @Override
    void sound(int times) {
        for (int i = 0; i < times; i++)
            System.out.println(name + " woof " + (i + 1));
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " meows!");
    }

    @Override
    void sound(int times) {
        for (int i = 0; i < times; i++)
            System.out.println(name + " meow " + (i + 1));
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal("Animal");
        Dog d = new Dog("Rex");
        Cat c = new Cat("Whiskers");

        System.out.println("--- Overloading ---");
        a.sound();
        a.sound(2);
        a.sound("loud");

        System.out.println("\n--- Overriding: Dog ---");
        d.sound();
        d.sound(2);
        d.sound("excited");

        System.out.println("\n--- Overriding: Cat ---");
        c.sound();
        c.sound(2);
        c.sound("angry");
    }
}
