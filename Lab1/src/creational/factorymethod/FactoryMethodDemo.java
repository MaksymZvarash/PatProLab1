package creational.factorymethod;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Circle");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Square");
    }
}

abstract class Creator {
    abstract Shape createShape();

    public void render() {
        Shape shape = createShape();
        shape.draw();
    }
}

class CircleCreator extends Creator {
    Shape createShape() {
        return new Circle();
    }
}

class SquareCreator extends Creator {
    Shape createShape() {
        return new Square();
    }
}

public class FactoryMethodDemo {
    public static void run() {
        Creator creator = new CircleCreator();
        creator.render();

        creator = new SquareCreator();
        creator.render();
    }
}