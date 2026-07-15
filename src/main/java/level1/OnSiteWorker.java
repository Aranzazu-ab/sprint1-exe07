package level1;

public class OnSiteWorker extends Worker {
    private static final double GASOLINE= 200;

    public OnSiteWorker(String name, String surname, double priceHour){
        super(name, surname, priceHour);
    }


    @Override
    public double calculateSalary(double hoursWorked){
        if (hoursWorked<0){
            throw new IllegalArgumentException("The worked hours can't be negative");
        }
        return super.calculateSalary(hoursWorked)+ GASOLINE;
    }


    public String completeWorkerName (){
        return getName() +" "+ getSurname();
    }




}
