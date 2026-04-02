import creational.singleton.SingletonDemo;
import creational.factory.FactoryDemo;
import creational.factorymethod.FactoryMethodDemo;
import creational.abstractfactory.AbstractFactoryDemo;
import creational.builder.BuilderDemo;
import creational.prototype.PrototypeDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n=-=-= Singleton =-=-=");
        SingletonDemo.run();
        System.out.println("\n=-=-= Factory =-=-=");
        FactoryDemo.run();
        System.out.println("\n=-=-= Factory Method =-=-=");
        FactoryMethodDemo.run();
        System.out.println("\n=-=-= Abstract Factory =-=-=");
        AbstractFactoryDemo.run();
        System.out.println("\n=-=-= Builder =-=-=");
        BuilderDemo.run();
        System.out.println("\n=-=-= Prototype =-=-=");
        PrototypeDemo.run();
    }
}