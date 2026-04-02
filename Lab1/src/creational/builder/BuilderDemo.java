package creational.builder;

class Computer {
    private String CPU;
    private String RAM;

    private Computer() {}

    public static class Builder {
        private String CPU;
        private String RAM;

        public Builder setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public Builder setRAM(String RAM) {
            this.RAM = RAM;
            return this;
        }

        public Computer build() {
            Computer pc = new Computer();
            pc.CPU = this.CPU;
            pc.RAM = this.RAM;
            return pc;
        }
    }

    public void show() {
        System.out.println("PC: " + CPU + ", " + RAM);
    }
}

public class BuilderDemo {
    public static void run() {
        Computer pc = new Computer.Builder()
                .setCPU("Intel i7")
                .setRAM("32GB")
                .build();

        pc.show();
    }
}