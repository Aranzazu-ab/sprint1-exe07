package level3;

import level1.Worker;

public class Main {
    public static void main(String[] args) {
        Worker worker = new Worker("Anna", "Garcia", 20);
        Serializer.export(worker);
    }
}
