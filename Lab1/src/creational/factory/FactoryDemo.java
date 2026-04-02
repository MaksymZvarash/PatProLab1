package creational.factory;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Малюється коло");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Малюється квадрат");
    }
}

class ShapeFactory {
    public static Shape createShape(String type) {
        if (type.equalsIgnoreCase("circle")) return new Circle();
        if (type.equalsIgnoreCase("square")) return new Square();
        return null;
    }
}

public class FactoryDemo {
    public static void run() {
        Shape s1 = ShapeFactory.createShape("circle");
        Shape s2 = ShapeFactory.createShape("square");

        s1.draw();
        s2.draw();
    }
}