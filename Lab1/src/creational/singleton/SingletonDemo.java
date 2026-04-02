package creational.singleton;

class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void show() {
        System.out.println("Патерн Singleton: працює");
    }
}

public class SingletonDemo {
    public static void run() {
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.show();
        System.out.println("Той самий об'єкт: " + (s1 == s2));
    }
}