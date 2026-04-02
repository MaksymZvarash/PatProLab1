package creational.prototype;

class Prototype implements Cloneable {
    private String name;

    public Prototype(String name) {
        this.name = name;
    }

    public Prototype clone() {
        return new Prototype(this.name);
    }

    public void show() {
        System.out.println("Prototype: " + name);
    }
}

public class PrototypeDemo {
    public static void run() {
        Prototype original = new Prototype("Original");
        Prototype copy = original.clone();

        original.show();
        copy.show();
    }
}