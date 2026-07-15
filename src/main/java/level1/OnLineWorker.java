package level1;

public class OnLineWorker extends Worker {
    private static final double INTERNET_RATE = 100;

    public OnLineWorker (String name, String surname, double priceHour){
        super(name, surname, priceHour);
    }

    @Override
    public double calculateSalary(double hoursWorked){
        if (hoursWorked<0) {
            throw new IllegalArgumentException("The worked hours can't be negative");
        }
        return super.calculateSalary(hoursWorked) + INTERNET_RATE;
    }

    @Deprecated
    public double twoMonthsSalary(double hoursWorked){
        return calculateSalary(hoursWorked) * 2;
    }

}
