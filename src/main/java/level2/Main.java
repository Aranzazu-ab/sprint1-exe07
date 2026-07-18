package level2;

import level1.Worker;

public class Main {
    public static void main(String[] args) {

        Worker worker = new Worker("Ana", "Garcia", 20);

        if (Worker.class.isAnnotationPresent(MyAnnotation.class)) {

            MyAnnotation annotation = Worker.class.getAnnotation(MyAnnotation.class);

            System.out.println("Name: " + worker.getName());
            System.out.println("Directory: " + annotation.directory());
        }
    }
}
