package level1;

public class OnLineWorker extends Worker {
    private static double internetRate = 100;

    public OnLineWorker (String name, String surname, double priceHour){
        super(name, surname, priceHour);
    }

    @Override
    public double calculateSalary(double hoursWorked){
        return (hoursWorked*getPriceHour()+ internetRate);
    }

}
