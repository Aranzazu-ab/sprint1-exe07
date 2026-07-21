package level2;

import level1.Worker;

public class Main {
    public static void main(String[] args) {
        Worker worker = new Worker("Ana", "Garcia", 20);
        Serializer.export(worker);
    }
}
