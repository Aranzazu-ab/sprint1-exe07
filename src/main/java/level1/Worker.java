package level1;

public class Worker {
    private final String name;
    private final String surname;
    private static double priceHour;

    public Worker(String name, String surname, double priceHour) {
        this.name = validateString(name, "name");
        this.surname = validateString(surname, "surname");
        this.priceHour = validateDouble(priceHour,"priceHour");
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
        validateDouble(hoursWorked, "worked hours");
        return (hoursWorked*priceHour);
    }

    private String validateString(String value, String fieldValue) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldValue + " can't be null or empty");
        }
        return value;
    }

    private double validateDouble(double value, String fieldValue){
        if (value<0){
            throw new IllegalArgumentException(fieldValue + " can't be negative");
        }
        return value;
    }
}
