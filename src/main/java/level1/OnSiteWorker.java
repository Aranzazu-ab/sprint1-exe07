package level1;

public class OnSiteWorker extends Worker {
    private static double gasoline= 200;

    public OnSiteWorker(String name, String surname, double priceHour){
        super(name, surname, priceHour);
    }


    @Override
    public double calculateSalary(double hoursWorked){
        return (hoursWorked* getPriceHour() + gasoline);
    }


}
