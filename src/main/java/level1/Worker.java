package level1;

import level2.MyAnnotation;

@MyAnnotation(directory = "output")
public class Worker {
    private final String name;
    private final String surname;
    private final double priceHour;

    public Worker(String name, String surname, double priceHour) {
        this.name = validateString(name, "name");
        this.surname = validateString(surname, "surname");
        this.priceHour = validatePositive(priceHour,"priceHour");
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getPriceHour() {
        return priceHour;
    }

    public double calculateSalary(double hoursWorked){
        validatePositive(hoursWorked, "worked hours");
        return (hoursWorked*priceHour);
    }

    private String validateString(String value, String fieldValue) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldValue + " can't be null or empty");
        }
        return value;
    }

    private double validatePositive(double value, String fieldValue){
        if (value<0){
            throw new IllegalArgumentException(fieldValue + " can't be negative");
        }
        return value;
    }
}
